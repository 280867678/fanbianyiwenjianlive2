package com.tencent.liteav.basic.module;

/* compiled from: TXCModule.java */
/* loaded from: classes2.dex */
public class a {
    private String mID = "";

    public void clearID() {
        synchronized (this) {
            if (this.mID.length() != 0) {
                TXCStatus.b(this.mID);
                this.mID = "";
            }
        }
    }

    public void finalize() throws Throwable {
        clearID();
        super.finalize();
    }

    public String getID() {
        return this.mID;
    }

    public Object getStatusValue(int i) {
        return TXCStatus.a(this.mID, i);
    }

    public void setID(String str) {
        clearID();
        synchronized (this) {
            if (str.length() != 0) {
                this.mID = str;
                TXCStatus.a(this.mID);
            }
        }
    }

    public boolean setStatusValue(int i, Object obj) {
        return TXCStatus.a(this.mID, i, obj);
    }
}
