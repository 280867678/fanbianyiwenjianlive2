package com.one.cucumber.entity;

/* loaded from: classes3.dex */
public class PatLivAdBean {
    private AddressBean address;

    /* renamed from: id */
    private int f29534id;
    private String linkAddr;
    private String linkType;
    private String name;
    private int type;

    public String getName() {
        return this.name;
    }

    public void setName(String str) {
        this.name = str;
    }

    public String getLinkType() {
        return this.linkType;
    }

    public void setLinkType(String str) {
        this.linkType = str;
    }

    public int getId() {
        return this.f29534id;
    }

    public void setId(int i) {
        this.f29534id = i;
    }

    public int getType() {
        return this.type;
    }

    public void setType(int i) {
        this.type = i;
    }

    public String getLinkAddr() {
        return this.linkAddr;
    }

    public void setLinkAddr(String str) {
        this.linkAddr = str;
    }

    public AddressBean getAddress() {
        return this.address;
    }

    public void setAddress(AddressBean addressBean) {
        this.address = addressBean;
    }

    public ADBean convertToADBean() {
        ADBean aDBean = new ADBean();
        aDBean.setFromLive(true);
        aDBean.setId(this.f29534id);
        aDBean.setAdName(this.name);
        aDBean.setType(this.type);
        try {
            aDBean.setLinkType(Integer.parseInt(this.linkType));
        } catch (NumberFormatException e) {
            e.printStackTrace();
        }
        aDBean.setLinkAddr(this.linkAddr);
        aDBean.setAddress(this.address);
        return aDBean;
    }
}
