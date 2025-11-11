package com.example.bank;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * 表示带有交易记录与客户姓名的银行账户。
 */
public class NewAccount extends Account {

    /**
     * 账户持有人的姓名。
     */
    private String name;

    /**
     * 账户的所有交易记录。
     */
    private final List<Transaction> transactions = new ArrayList<>();

    /**
     * 构造一个带有姓名、编号、初始余额与年利率的新账户。
     *
     * @param id                 账户编号
     * @param balance            初始余额
     * @param name               客户姓名
     * @param annualInterestRate 年利率
     */
    public NewAccount(int id, double balance, String name, double annualInterestRate) {
        super(id, balance);
        this.name = name;
        setAnnualInterestRate(annualInterestRate);
    }

    /**
     * 返回客户姓名。
     *
     * @return 客户姓名
     */
    public String getName() {
        return name;
    }

    /**
     * 设置客户姓名。
     *
     * @param name 客户姓名
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 返回交易记录的只读视图。
     *
     * @return 交易记录列表
     */
    public List<Transaction> getTransactions() {
        return Collections.unmodifiableList(transactions);
    }

    @Override
    public void withdraw(double amount) {
        withdraw(amount, "");
    }

    /**
     * 带描述信息的取款操作。
     *
     * @param amount      取款金额
     * @param description 交易描述
     */
    public void withdraw(double amount, String description) {
        super.withdraw(amount);
        addTransaction('W', amount, description);
    }

    @Override
    public void deposit(double amount) {
        deposit(amount, "");
    }

    /**
     * 带描述信息的存款操作。
     *
     * @param amount      存款金额
     * @param description 交易描述
     */
    public void deposit(double amount, String description) {
        super.deposit(amount);
        addTransaction('D', amount, description);
    }

    /**
     * 创建并记录一笔交易。
     *
     * @param type        交易类型
     * @param amount      交易金额
     * @param description 交易描述
     */
    private void addTransaction(char type, double amount, String description) {
        transactions.add(new Transaction(type, amount, getBalance(), description));
    }
}
