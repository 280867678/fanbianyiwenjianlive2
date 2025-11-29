package co.tinode.tinodesdk.model;

import java.io.Serializable;
import java.util.List;

/* loaded from: classes2.dex */
public class JCMallData implements Serializable {
    long amount;
    int applicationId;
    long buyNum = 0;
    long buyTotalPrice = 0;
    int createBy;
    String createTime;
    int fixed;

    /* renamed from: id */
    String f3968id;
    List<JCSkuPrice> list;
    String logo;
    long money;
    String name;
    String num;
    int onlyOne;
    int openStatus;
    String remark;
    int sort;
    int typeId;
    String typeName;
    int updateBy;
    String updateTime;

    public String getId() {
        return this.f3968id;
    }

    public void setId(String str) {
        this.f3968id = str;
    }

    public String getLogo() {
        return this.logo;
    }

    public void setLogo(String str) {
        this.logo = str;
    }

    public int getTypeId() {
        return this.typeId;
    }

    public void setTypeId(int i) {
        this.typeId = i;
    }

    public String getRemark() {
        return this.remark;
    }

    public void setRemark(String str) {
        this.remark = str;
    }

    public long getMoney() {
        return this.money;
    }

    public void setMoney(long j) {
        this.money = j;
    }

    public int getOpenStatus() {
        return this.openStatus;
    }

    public void setOpenStatus(int i) {
        this.openStatus = i;
    }

    public String getCreateTime() {
        return this.createTime;
    }

    public void setCreateTime(String str) {
        this.createTime = str;
    }

    public String getUpdateTime() {
        return this.updateTime;
    }

    public void setUpdateTime(String str) {
        this.updateTime = str;
    }

    public int getCreateBy() {
        return this.createBy;
    }

    public void setCreateBy(int i) {
        this.createBy = i;
    }

    public int getUpdateBy() {
        return this.updateBy;
    }

    public void setUpdateBy(int i) {
        this.updateBy = i;
    }

    public String getTypeName() {
        return this.typeName;
    }

    public void setTypeName(String str) {
        this.typeName = str;
    }

    public String getNum() {
        return this.num;
    }

    public void setNum(String str) {
        this.num = str;
    }

    public int getSort() {
        return this.sort;
    }

    public void setSort(int i) {
        this.sort = i;
    }

    public int getApplicationId() {
        return this.applicationId;
    }

    public void setApplicationId(int i) {
        this.applicationId = i;
    }

    public int getOnlyOne() {
        return this.onlyOne;
    }

    public void setOnlyOne(int i) {
        this.onlyOne = i;
    }

    public List<JCSkuPrice> getList() {
        return this.list;
    }

    public void setList(List<JCSkuPrice> list) {
        this.list = list;
    }

    public long getBuyNum() {
        return this.buyNum;
    }

    public void setBuyNum(long j) {
        this.buyNum = j;
    }

    public long getBuyTotalPrice() {
        return this.buyTotalPrice;
    }

    public void setBuyTotalPrice(long j) {
        this.buyTotalPrice = j;
    }

    public long getAmount() {
        return this.amount;
    }

    public void setAmount(long j) {
        this.amount = j;
    }

    public int getFixed() {
        return this.fixed;
    }

    public void setFixed(int i) {
        this.fixed = i;
    }

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }
}
