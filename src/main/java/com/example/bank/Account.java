package com.example.bank;

import java.util.Date;

/**
 * 表示一个基础银行账户，包含账户编号、余额、年利率以及开户日期等信息。
 */
public class Account {

    /**
     * 账户编号。
     */
    private int id;

    /**
     * 当前账户余额。
     */
    private double balance;

    /**
     * 当前账户的年利率，示例：0.015 表示 1.5%。
     */
    private double annualInterestRate;

    /**
     * 账户开户日期。
     */
    private final Date dateCreated;

    /**
     * 创建一个默认账户，余额、编号与年利率均为 0。
     */
    public Account() {
        this.dateCreated = new Date();
    }

    /**
     * 使用指定编号与初始余额创建账户。
     *
     * @param id      账户编号
     * @param balance 初始余额
     */
    public Account(int id, double balance) {
        this();
        this.id = id;
        this.balance = balance;
    }

    /**
     * 返回账户编号。
     *
     * @return 账户编号
     */
    public int getId() {
        return id;
    }

    /**
     * 设置账户编号。
     *
     * @param id 账户编号
     */
    public void setId(int id) {
        this.id = id;
    }

    /**
     * 返回当前余额。
     *
     * @return 当前余额
     */
    public double getBalance() {
        return balance;
    }

    /**
     * 设置账户余额。
     *
     * @param balance 账户余额
     */
    public void setBalance(double balance) {
        this.balance = balance;
    }

    /**
     * 返回账户年利率。
     *
     * @return 年利率
     */
    public double getAnnualInterestRate() {
        return annualInterestRate;
    }

    /**
     * 设置账户年利率。
     *
     * @param annualInterestRate 年利率
     */
    public void setAnnualInterestRate(double annualInterestRate) {
        if (annualInterestRate < 0) {
            throw new IllegalArgumentException("年利率不能为负数");
        }
        this.annualInterestRate = annualInterestRate;
    }

    /**
     * 返回账户开户日期。
     *
     * @return 开户日期
     */
    public Date getDateCreated() {
        return new Date(dateCreated.getTime());
    }

    /**
     * 返回月利率，即年利率除以 12。
     *
     * @return 月利率
     */
    public double getMonthlyInterestRate() {
        return annualInterestRate / 12.0;
    }

    /**
     * 从账户中取出指定金额。
     *
     * @param amount 取款金额
     */
    public void withdraw(double amount) {
        validateAmount(amount);
        if (amount > balance) {
            throw new IllegalArgumentException("取款金额超过当前余额");
        }
        balance -= amount;
    }

    /**
     * 向账户中存入指定金额。
     *
     * @param amount 存款金额
     */
    public void deposit(double amount) {
        validateAmount(amount);
        balance += amount;
    }

    /**
     * 验证金额是否合法。
     *
     * @param amount 金额
     */
    protected void validateAmount(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("金额必须为正数");
        }
    }
}
