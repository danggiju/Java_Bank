package com.bank;

import javax.swing.*;
import javax.swing.border.*;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import java.util.Random;

public class BankUI extends JFrame {

    private ArrayList<Member> members = new ArrayList<>();
    private ArrayList<Account> accounts = new ArrayList<>();
    private Random random = new Random();
    private static final double INTEREST_RATE = 0.03;

    // 색상 테마
    private static final Color BG_COLOR       = new Color(15, 23, 42);
    private static final Color CARD_COLOR     = new Color(30, 41, 59);
    private static final Color ACCENT_COLOR   = new Color(99, 102, 241);
    private static final Color SUCCESS_COLOR  = new Color(34, 197, 94);
    private static final Color DANGER_COLOR   = new Color(239, 68, 68);
    private static final Color TEXT_COLOR     = new Color(226, 232, 240);
    private static final Color MUTED_COLOR    = new Color(100, 116, 139);

    private JPanel mainPanel;
    private JTextArea logArea;

    public BankUI() {
        setTitle("Bank System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(900, 650);
        setLocationRelativeTo(null);
        setResizable(false);

        mainPanel = new JPanel(new BorderLayout(0, 0));
        mainPanel.setBackground(BG_COLOR);

        // 왼쪽 사이드바
        JPanel sidebar = buildSidebar();
        mainPanel.add(sidebar, BorderLayout.WEST);

        // 오른쪽 로그 영역
        JPanel logPanel = buildLogPanel();
        mainPanel.add(logPanel, BorderLayout.CENTER);

        add(mainPanel);
        setVisible(true);

        log("[시작] 은행 시스템이 시작되었습니다.");
    }

    // ─── 사이드바 ───────────────────────────────────────────
    private JPanel buildSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBackground(CARD_COLOR);
        sidebar.setPreferredSize(new Dimension(230, 650));
        sidebar.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 20));

        // 타이틀
        JLabel title = new JLabel("[ BankSystem ]");
        title.setFont(new Font("맑은 고딕", Font.BOLD, 18));
        title.setForeground(TEXT_COLOR);
        title.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(title);

        JLabel subtitle = new JLabel("미니 프로젝트");
        subtitle.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
        subtitle.setForeground(MUTED_COLOR);
        subtitle.setAlignmentX(Component.LEFT_ALIGNMENT);
        sidebar.add(subtitle);

        sidebar.add(Box.createVerticalStrut(30));

        // 메뉴 버튼들
        String[][] menus = {
            {"  회원가입",   "register"},
            {"  계좌 개설",  "open"},
            {"  입금",       "deposit"},
            {"  출금",       "withdraw"},
            {"  송금",       "transfer"},
            {"  계좌 조회",  "list"},
            {"  이자 지급",  "interest"},
        };

        for (String[] menu : menus) {
            JButton btn = makeMenuButton(menu[0], menu[1]);
            sidebar.add(btn);
            sidebar.add(Box.createVerticalStrut(8));
        }

        sidebar.add(Box.createVerticalGlue());

        // 종료 버튼
        JButton exitBtn = makeMenuButton("  종료", "exit");
        exitBtn.setBackground(new Color(60, 30, 30));
        exitBtn.setForeground(DANGER_COLOR);
        sidebar.add(exitBtn);

        return sidebar;
    }

    private JButton makeMenuButton(String text, String action) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("맑은 고딕", Font.PLAIN, 14));
        btn.setForeground(TEXT_COLOR);
        btn.setBackground(new Color(45, 55, 72));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(BorderFactory.createEmptyBorder(8, 14, 8, 14));
        btn.setAlignmentX(Component.LEFT_ALIGNMENT);

        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(ACCENT_COLOR); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(new Color(45, 55, 72)); }
        });

        btn.addActionListener(e -> handleAction(action));
        return btn;
    }

    // ─── 로그 패널 ──────────────────────────────────────────
    private JPanel buildLogPanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBackground(BG_COLOR);
        panel.setBorder(BorderFactory.createEmptyBorder(30, 20, 30, 30));

        JLabel header = new JLabel("거래 내역");
        header.setFont(new Font("맑은 고딕", Font.BOLD, 16));
        header.setForeground(TEXT_COLOR);
        header.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));
        panel.add(header, BorderLayout.NORTH);

        logArea = new JTextArea();
        logArea.setEditable(false);
        logArea.setBackground(CARD_COLOR);
        logArea.setForeground(TEXT_COLOR);
        logArea.setFont(new Font("맑은 고딕", Font.PLAIN, 13));
        logArea.setBorder(BorderFactory.createEmptyBorder(14, 14, 14, 14));
        logArea.setLineWrap(true);
        logArea.setWrapStyleWord(true);

        JScrollPane scroll = new JScrollPane(logArea);
        scroll.setBorder(BorderFactory.createLineBorder(new Color(51, 65, 85), 1));
        scroll.getVerticalScrollBar().setBackground(CARD_COLOR);
        panel.add(scroll, BorderLayout.CENTER);

        // 하단 지우기 버튼
        JButton clearBtn = new JButton("내역 지우기");
        clearBtn.setFont(new Font("맑은 고딕", Font.PLAIN, 12));
        clearBtn.setForeground(MUTED_COLOR);
        clearBtn.setBackground(BG_COLOR);
        clearBtn.setBorderPainted(false);
        clearBtn.setFocusPainted(false);
        clearBtn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        clearBtn.setBorder(BorderFactory.createEmptyBorder(8, 0, 0, 0));
        clearBtn.setHorizontalAlignment(SwingConstants.RIGHT);
        clearBtn.addActionListener(e -> logArea.setText(""));
        panel.add(clearBtn, BorderLayout.SOUTH);

        return panel;
    }

    // ─── 액션 핸들러 ────────────────────────────────────────
    private void handleAction(String action) {
        switch (action) {
            case "register" -> showRegister();
            case "open"     -> showOpenAccount();
            case "deposit"  -> showDeposit();
            case "withdraw" -> showWithdraw();
            case "transfer" -> showTransfer();
            case "list"     -> showList();
            case "interest" -> giveInterest();
            case "exit"     -> {
                log("이용해주셔서 감사합니다.");
                System.exit(0);
            }
        }
    }

    // ─── 팝업 다이얼로그들 ──────────────────────────────────

    /** 회원가입 */
    private void showRegister() {
        JDialog dialog = makeDialog("회원가입", 380, 280);
        JPanel p = dialogPanel();

        JTextField nameField  = styledField();
        JTextField phoneField = styledField();

        p.add(label("이름"));        p.add(nameField);
        p.add(label("전화번호 (11자리)")); p.add(phoneField);
        p.add(new JLabel());

        JButton submit = accentButton("가입하기");
        submit.addActionListener(e -> {
            String name  = nameField.getText().trim();
            String phone = phoneField.getText().trim();
            if (name.isEmpty() || phone.isEmpty()) {
                warn("이름과 전화번호를 입력해주세요."); return;
            }
            if (phone.length() != 11) {
                warn("전화번호는 11자리로 입력해주세요."); return;
            }
            members.add(new Member(name, phone));
            log("[완료] 회원가입! " + name + "님 환영합니다.");
            dialog.dispose();
        });
        p.add(submit);

        dialog.add(p);
        dialog.setVisible(true);
    }

    /** 계좌 개설 */
    private void showOpenAccount() {
        if (members.isEmpty()) { warn("먼저 회원가입을 해주세요."); return; }

        JDialog dialog = makeDialog("계좌 개설", 380, 340);
        JPanel p = dialogPanel();

        // 회원 선택
        String[] memberNames = members.stream().map(Member::getName).toArray(String[]::new);
        JComboBox<String> memberBox = styledCombo(memberNames);

        String[] types = {"예금계좌", "입출금계좌", "대출계좌"};
        JComboBox<String> typeBox = styledCombo(types);

        JTextField balanceField = styledField();
        JTextField limitField   = styledField();
        JLabel limitLabel = label("한도");

        typeBox.addActionListener(e -> {
            int sel = typeBox.getSelectedIndex();
            limitLabel.setText(sel == 1 ? "1회 출금 한도" : "대출 한도");
            limitField.setVisible(sel != 0);
            limitLabel.setVisible(sel != 0);
            dialog.revalidate();
        });
        limitField.setVisible(false);
        limitLabel.setVisible(false);

        p.add(label("회원 선택")); p.add(memberBox);
        p.add(label("계좌 종류")); p.add(typeBox);
        p.add(label("초기 잔액")); p.add(balanceField);
        p.add(limitLabel);        p.add(limitField);
        p.add(new JLabel());

        JButton submit = accentButton("개설하기");
        submit.addActionListener(e -> {
            try {
                String owner   = (String) memberBox.getSelectedItem();
                int    type    = typeBox.getSelectedIndex();
                int    balance = type == 2 ? 0 : Integer.parseInt(balanceField.getText().trim());
                String accNum  = (random.nextInt(900)+100)+"-"+(random.nextInt(900)+100)+"-"+(random.nextInt(900)+100);

                if (type == 0) {
                    accounts.add(new SavingsAccount(accNum, owner, balance, INTEREST_RATE));
                } else if (type == 1) {
                    int limit = Integer.parseInt(limitField.getText().trim());
                    accounts.add(new CheckingAccount(accNum, owner, balance, limit));
                } else {
                    int loanLimit = Integer.parseInt(limitField.getText().trim());
                    accounts.add(new LoanAccount(accNum, owner, 0, loanLimit));
                }
                log("[완료] 계좌 개설! [" + accNum + "] " + owner + "님 (" + accounts.get(accounts.size()-1).getAccountType() + ")");
                dialog.dispose();
            } catch (NumberFormatException ex) {
                warn("숫자를 올바르게 입력해주세요.");
            }
        });
        p.add(submit);

        dialog.add(p);
        dialog.setVisible(true);
    }

    /** 입금 */
    private void showDeposit() {
        if (accounts.isEmpty()) { warn("개설된 계좌가 없습니다."); return; }

        JDialog dialog = makeDialog("입금", 380, 260);
        JPanel p = dialogPanel();

        JComboBox<String> accBox = accountCombo();
        JLabel balanceLabel = new JLabel(String.format("%,d원", accounts.get(0).getBalance()));
        balanceLabel.setForeground(new Color(99, 202, 241));
        balanceLabel.setFont(new Font("맑은 고딕", Font.BOLD, 13));

        accBox.addActionListener(e -> {
            int idx = accBox.getSelectedIndex();
            if (idx >= 0) balanceLabel.setText(String.format("%,d원", accounts.get(idx).getBalance()));
        });

        JTextField amtField = styledField();

        p.add(label("계좌 선택"));  p.add(accBox);
        p.add(label("현재 잔액"));  p.add(balanceLabel);
        p.add(label("입금액"));     p.add(amtField);
        p.add(new JLabel());

        JButton submit = accentButton("입금하기");
        submit.addActionListener(e -> {
            try {
                int idx = accBox.getSelectedIndex();
                int amt = Integer.parseInt(amtField.getText().trim());
                ((Transferable) accounts.get(idx)).deposit(amt);
                log("[입금] " + String.format("%,d", amt) + "원 -> " + accounts.get(idx).getOwner() + "님");
                dialog.dispose();
            } catch (NegativeAmountException ex) {
                warn("잘못된 금액: " + ex.getMessage());
            } catch (NumberFormatException ex) {
                warn("숫자를 올바르게 입력해주세요.");
            } catch (Exception ex) {
                warn("오류: " + ex.getMessage());
            }
        });
        p.add(submit);

        dialog.add(p);
        dialog.setVisible(true);
    }

    /** 출금 */
    private void showWithdraw() {
        if (accounts.isEmpty()) { warn("개설된 계좌가 없습니다."); return; }

        JDialog dialog = makeDialog("출금", 380, 260);
        JPanel p = dialogPanel();

        JComboBox<String> accBox = accountCombo();
        JLabel balanceLabel = new JLabel(String.format("%,d원", accounts.get(0).getBalance()));
        balanceLabel.setForeground(new Color(99, 202, 241));
        balanceLabel.setFont(new Font("맑은 고딕", Font.BOLD, 13));

        accBox.addActionListener(e -> {
            int idx = accBox.getSelectedIndex();
            if (idx >= 0) balanceLabel.setText(String.format("%,d원", accounts.get(idx).getBalance()));
        });

        JTextField amtField = styledField();

        p.add(label("계좌 선택"));  p.add(accBox);
        p.add(label("현재 잔액"));  p.add(balanceLabel);
        p.add(label("출금액"));     p.add(amtField);
        p.add(new JLabel());

        JButton submit = accentButton("출금하기");
        submit.addActionListener(e -> {
            try {
                int idx = accBox.getSelectedIndex();
                int amt = Integer.parseInt(amtField.getText().trim());
                ((Transferable) accounts.get(idx)).withdraw(amt);
                log("[출금] " + String.format("%,d", amt) + "원 <- " + accounts.get(idx).getOwner() + "님");
                dialog.dispose();
            } catch (InsufficientBalanceException ex) {
                warn("잔액 부족: " + ex.getMessage());
            } catch (NegativeAmountException ex) {
                warn("잘못된 금액: " + ex.getMessage());
            } catch (NumberFormatException ex) {
                warn("숫자를 올바르게 입력해주세요.");
            } catch (Exception ex) {
                warn("오류: " + ex.getMessage());
            }
        });
        p.add(submit);

        dialog.add(p);
        dialog.setVisible(true);
    }

    /** 송금 */
    private void showTransfer() {
        if (accounts.size() < 2) { warn("송금하려면 계좌가 2개 이상 필요합니다."); return; }

        JDialog dialog = makeDialog("송금", 380, 300);
        JPanel p = dialogPanel();

        // toBox의 실제 accounts 인덱스를 저장하는 배열
        int[] toIndexMap = new int[accounts.size() - 1];

        JComboBox<String> fromBox = accountCombo();
        JLabel balanceLabel = new JLabel(String.format("%,d원", accounts.get(0).getBalance()));
        balanceLabel.setForeground(new Color(99, 202, 241));
        balanceLabel.setFont(new Font("맑은 고딕", Font.BOLD, 13));

        JComboBox<String> toBox = new JComboBox<>();
        toBox.setBackground(CARD_COLOR);
        toBox.setForeground(TEXT_COLOR);
        toBox.setFont(new Font("맑은 고딕", Font.PLAIN, 13));

        // fromBox 선택 시 toBox 갱신
        fromBox.addActionListener(e -> {
            int fromIdx = fromBox.getSelectedIndex();
            if (fromIdx < 0) return;
            balanceLabel.setText(String.format("%,d원", accounts.get(fromIdx).getBalance()));

            toBox.removeAllItems();
            int mapIdx = 0;
            for (int i = 0; i < accounts.size(); i++) {
                if (i != fromIdx) {
                    Account a = accounts.get(i);
                    toBox.addItem(a.getOwner() + " [" + a.getAccountType() + "]");
                    toIndexMap[mapIdx++] = i;
                }
            }
        });

        // 초기 실행
        fromBox.getActionListeners()[0].actionPerformed(null);

        JTextField amtField = styledField();

        p.add(label("보내는 계좌"));  p.add(fromBox);
        p.add(label("현재 잔액"));    p.add(balanceLabel);
        p.add(label("받는 계좌"));    p.add(toBox);
        p.add(label("송금액"));       p.add(amtField);
        p.add(new JLabel());

        JButton submit = accentButton("송금하기");
        submit.addActionListener(e -> {
            try {
                int fromIdx = fromBox.getSelectedIndex();
                int toIdx   = toIndexMap[toBox.getSelectedIndex()]; // 실제 인덱스로 변환
                int amt = Integer.parseInt(amtField.getText().trim());
                ((Transferable) accounts.get(fromIdx)).transfer(accounts.get(toIdx), amt);
                log("[송금] " + accounts.get(fromIdx).getOwner() + " -> " + accounts.get(toIdx).getOwner() + " " + String.format("%,d", amt) + "원");
                dialog.dispose();
            } catch (InsufficientBalanceException ex) {
                warn("잔액 부족: " + ex.getMessage());
            } catch (NegativeAmountException ex) {
                warn("잘못된 금액: " + ex.getMessage());
            } catch (NumberFormatException ex) {
                warn("숫자를 올바르게 입력해주세요.");
            } catch (Exception ex) {
                warn("오류: " + ex.getMessage());
            }
        });
        p.add(submit);

        dialog.add(p);
        dialog.setVisible(true);
    }

    /** 계좌 조회 */
    private void showList() {
        if (accounts.isEmpty()) { log("[조회] 개설된 계좌가 없습니다."); return; }
        log("------------------------");
        log("[계좌 목록]");
        for (Account acc : accounts) {
            log("  " + acc.toString());
        }
        log("------------------------");
    }

    /** 이자 지급 */
    private void giveInterest() {
        boolean any = false;
        for (Account acc : accounts) {
            if (acc instanceof SavingsAccount) {
                try {
                    ((SavingsAccount) acc).addInterest();
                    log("[이자] " + acc.getOwner() + "님 잔액: " + String.format("%,d", acc.getBalance()) + "원");
                    any = true;
                } catch (NegativeAmountException ex) {
                    warn("이자 지급 오류: " + ex.getMessage());
                }
            }
        }
        if (!any) log("[이자] 이자 지급 대상 계좌(예금계좌)가 없습니다.");
    }

    // ─── UI 헬퍼 메서드들 ───────────────────────────────────

    private JDialog makeDialog(String title, int w, int h) {
        JDialog d = new JDialog(this, title, true);
        d.setSize(w, h);
        d.setLocationRelativeTo(this);
        d.setResizable(false);
        d.getContentPane().setBackground(BG_COLOR);
        return d;
    }

    private JPanel dialogPanel() {
        JPanel p = new JPanel(new GridLayout(0, 2, 10, 12));
        p.setBackground(BG_COLOR);
        p.setBorder(BorderFactory.createEmptyBorder(24, 24, 24, 24));
        return p;
    }

    private JLabel label(String text) {
        JLabel l = new JLabel(text);
        l.setForeground(MUTED_COLOR);
        l.setFont(new Font("맑은 고딕", Font.PLAIN, 13));
        return l;
    }

    private JTextField styledField() {
        JTextField f = new JTextField();
        f.setBackground(CARD_COLOR);
        f.setForeground(TEXT_COLOR);
        f.setCaretColor(TEXT_COLOR);
        f.setFont(new Font("맑은 고딕", Font.PLAIN, 13));
        f.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createLineBorder(new Color(51, 65, 85)),
            BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        return f;
    }

    private <T> JComboBox<T> styledCombo(T[] items) {
        JComboBox<T> box = new JComboBox<>(items);
        box.setBackground(CARD_COLOR);
        box.setForeground(TEXT_COLOR);
        box.setFont(new Font("맑은 고딕", Font.PLAIN, 13));
        return box;
    }

    private JComboBox<String> accountCombo() {
        String[] items = new String[accounts.size()];
        for (int i = 0; i < accounts.size(); i++) {
            Account a = accounts.get(i);
            items[i] = a.getOwner() + " [" + a.getAccountType() + "]";
        }
        return styledCombo(items);
    }

    private JButton accentButton(String text) {
        JButton btn = new JButton(text);
        btn.setBackground(ACCENT_COLOR);
        btn.setForeground(Color.WHITE);
        btn.setFont(new Font("맑은 고딕", Font.BOLD, 13));
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        return btn;
    }

    private void log(String msg) {
        logArea.append(msg + "\n");
        logArea.setCaretPosition(logArea.getDocument().getLength());
    }

    private void warn(String msg) {
        JOptionPane.showMessageDialog(this, msg, "알림", JOptionPane.WARNING_MESSAGE);
    }

    // ─── main ───────────────────────────────────────────────
    public static void main(String[] args) {
        SwingUtilities.invokeLater(BankUI::new);
    }
}
