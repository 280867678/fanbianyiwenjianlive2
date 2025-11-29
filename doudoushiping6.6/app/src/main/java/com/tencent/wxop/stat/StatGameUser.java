package com.tencent.wxop.stat;

/* loaded from: classes5.dex */
public class StatGameUser implements Cloneable {

    /* renamed from: a */
    private String f46717a;

    /* renamed from: b */
    private String f46718b;

    /* renamed from: c */
    private String f46719c;

    public StatGameUser() {
        this.f46717a = "";
        this.f46718b = "";
        this.f46719c = "";
    }

    public StatGameUser(String str, String str2, String str3) {
        this.f46717a = "";
        this.f46718b = "";
        this.f46719c = "";
        this.f46718b = str;
        this.f46717a = str2;
        this.f46719c = str3;
    }

    public StatGameUser clone() {
        try {
            return (StatGameUser) super.clone();
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public String getAccount() {
        return this.f46718b;
    }

    public String getLevel() {
        return this.f46719c;
    }

    public String getWorldName() {
        return this.f46717a;
    }

    public void setAccount(String str) {
        this.f46718b = str;
    }

    public void setLevel(String str) {
        this.f46719c = str;
    }

    public void setWorldName(String str) {
        this.f46717a = str;
    }

    public String toString() {
        return "StatGameUser [worldName=" + this.f46717a + ", account=" + this.f46718b + ", level=" + this.f46719c + "]";
    }
}
