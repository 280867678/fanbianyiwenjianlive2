package com.one.cucumber.p282e.p283a;

import com.one.cucumber.constants.C8917j;
import org.xutils.p602db.annotation.Column;
import org.xutils.p602db.annotation.Table;

@Table(name = C8917j.C8921d.f29404a)
/* renamed from: com.one.cucumber.e.a.c */
/* loaded from: classes3.dex */
public class C8937c {
    @Column(name = C8917j.C8921d.f29408e, property = "unique")
    private String hotMovId;
    @Column(isId = true, name = "id")

    /* renamed from: id */
    private int f29463id;
    @Column(name = C8917j.C8921d.f29406c)
    public String myInviteCode;
    @Column(name = C8917j.C8921d.f29407d)
    private long saveHotTime;

    public C8937c() {
    }

    public C8937c(int i, String str, long j, String str2) {
        this.f29463id = i;
        this.myInviteCode = str;
        this.saveHotTime = j;
        this.hotMovId = str2;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }

    public int getId() {
        return this.f29463id;
    }

    public void setId(int i) {
        this.f29463id = i;
    }

    public long getSaveHotTime() {
        return this.saveHotTime;
    }

    public void setSaveHotTime(long j) {
        this.saveHotTime = j;
    }

    public String getHotMovId() {
        return this.hotMovId;
    }

    public void setHotMovId(String str) {
        this.hotMovId = str;
    }
}
