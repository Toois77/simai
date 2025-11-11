package com.example.bank;

import java.text.SimpleDateFormat;
import java.util.Locale;

/**
 * 演示账户操作的主程序，按照实验要求构造账户并输出交易清单。
 */
public class Main {

    /**
     * 程序入口。
     *
     * @param args 命令行参数
     */
    public static void main(String[] args) {
        NewAccount account = new NewAccount(9527, 10_000, "huaan", 0.015);

        account.deposit(5_000, "家庭汇款");
        account.deposit(4_000, "勤工俭学");
        account.deposit(3_000, "奖学金");

        account.withdraw(300, "请同学吃饭");
        account.withdraw(40, "麦当劳晚餐");
        account.withdraw(9_999, "华为 Pura70 Ultra");

        printStatement(account);
    }

    /**
     * 打印账户交易清单。
     *
     * @param account 账户
     */
    private static void printStatement(NewAccount account) {
        SimpleDateFormat format = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.CHINA);

        System.out.println("账户持有人: " + account.getName());
        System.out.printf(Locale.CHINA, "年利率: %.2f%%%n", account.getAnnualInterestRate() * 100);
        System.out.printf(Locale.CHINA, "月利率: %.4f%%%n", account.getMonthlyInterestRate() * 100);
        System.out.printf(Locale.CHINA, "当前余额: %.2f%n", account.getBalance());
        System.out.println("所有交易记录如下：");
        System.out.println("日期时间\t\t类型\t金额\t余额\t描述");

        for (Transaction transaction : account.getTransactions()) {
            System.out.printf(
                    Locale.CHINA,
                    "%s\t%c\t%.2f\t%.2f\t%s%n",
                    format.format(transaction.getDate()),
                    transaction.getType(),
                    transaction.getAmount(),
                    transaction.getBalance(),
                    transaction.getDescription()
            );
        }
    }
}
