package com.example.bank;

import java.util.Date;

/**
 * 表示账户中的一次交易，包含时间、类型、金额、交易后余额以及描述信息。
 */
public class Transaction {

    /**
     * 交易发生的时间。
     */
    private final Date date;

    /**
     * 交易类型，'D' 表示存款，'W' 表示取款。
     */
    private final char type;

    /**
     * 本次交易的金额。
     */
    private final double amount;

    /**
     * 交易完成后的账户余额。
     */
    private final double balance;

    /**
     * 交易描述信息。
     */
    private final String description;

    /**
     * 构造一个交易对象。
     *
     * @param type        交易类型，'D' 表示存款，'W' 表示取款
     * @param amount      交易金额
     * @param balance     交易后的账户余额
     * @param description 交易描述
     */
    public Transaction(char type, double amount, double balance, String description) {
        this.date = new Date();
        this.type = type;
        this.amount = amount;
        this.balance = balance;
        this.description = description;
    }

    /**
     * 返回交易时间。
     *
     * @return 交易时间
     */
    public Date getDate() {
        return new Date(date.getTime());
    }

    /**
     * 返回交易类型。
     *
     * @return 交易类型
     */
    public char getType() {
        return type;
    }

    /**
     * 返回交易金额。
     *
     * @return 交易金额
     */
    public double getAmount() {
        return amount;
    }

    /**
     * 返回交易后余额。
     *
     * @return 交易后余额
     */
    public double getBalance() {
        return balance;
    }

    /**
     * 返回交易描述。
     *
     * @return 交易描述
     */
    public String getDescription() {
        return description;
    }

    @Override
    public String toString() {
        return "Transaction{" +
                "date=" + date +
                ", type=" + type +
                ", amount=" + amount +
                ", balance=" + balance +
                ", description='" + description + '\'' +
                '}';
    }
}
