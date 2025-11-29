package com.one.cucumber.entity;

import com.success.wtsecret.base.C11999d;

/* loaded from: classes4.dex */
public class SysNoteBean {
    private String btnAddr;
    private String btnAddr2;
    private int btnType;
    private int btnType2;
    private String button1;
    private String button2;
    private String content;

    /* renamed from: id */
    private int f29556id;
    private String onShowTime;
    private String title;

    public String getTitle() {
        return this.title;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String getContent() {
        return this.content;
    }

    public void setContent(String str) {
        this.content = str;
    }

    public String getOnShowTime() {
        return this.onShowTime;
    }

    public void setOnShowTime(String str) {
        this.onShowTime = str;
    }

    public int getId() {
        return this.f29556id;
    }

    public void setId(int i) {
        this.f29556id = i;
    }

    public int getBtnType() {
        return this.btnType;
    }

    public void setBtnType(int i) {
        this.btnType = i;
    }

    public int getBtnType2() {
        return this.btnType2;
    }

    public void setBtnType2(int i) {
        this.btnType2 = i;
    }

    public String getButton1() {
        return this.button1;
    }

    public void setButton1(String str) {
        this.button1 = str;
    }

    public String getButton2() {
        return this.button2;
    }

    public void setButton2(String str) {
        this.button2 = str;
    }

    public String getBtnAddr() {
        return this.btnAddr;
    }

    public void setBtnAddr(String str) {
        this.btnAddr = str;
    }

    public String getBtnAddr2() {
        return this.btnAddr2;
    }

    public void setBtnAddr2(String str) {
        this.btnAddr2 = str;
    }

    public int getBtnCount() {
        return !C11999d.m31839a(getButton1()) ? !C11999d.m31839a(getButton2()) ? 2 : 1 : !C11999d.m31839a(getButton2()) ? 1 : 0;
    }

    public ADBean toAdBean1() {
        ADBean aDBean = new ADBean();
        aDBean.setAdName(getTitle());
        aDBean.setAdDesc(this.content);
        aDBean.setLinkType(this.btnType);
        aDBean.setLinkAddr(this.btnAddr);
        return aDBean;
    }

    public ADBean toAdBean2() {
        ADBean aDBean = new ADBean();
        aDBean.setAdName(getTitle());
        aDBean.setAdDesc(this.content);
        aDBean.setLinkType(this.btnType2);
        aDBean.setLinkAddr(this.btnAddr2);
        return aDBean;
    }
}
