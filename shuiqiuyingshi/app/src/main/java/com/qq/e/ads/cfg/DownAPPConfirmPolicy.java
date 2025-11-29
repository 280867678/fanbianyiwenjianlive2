package com.qq.e.comm.constants;

/* loaded from: classes6.dex */
public enum LoginType {
    Unknow(0),
    WeiXin(1),
    QQ(2);
    

    /* renamed from: a  reason: collision with root package name */
    private int f4087a;

    LoginType(int i) {
        this.f4087a = i;
        ordinal();
    }

    public int getValue() {
        return this.f4087a;
    }
}
