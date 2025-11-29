package com.one.cucumber.p282e.p283a;

import com.one.cucumber.constants.C8917j;
import org.xutils.p602db.annotation.Column;
import org.xutils.p602db.annotation.Table;

@Table(name = C8917j.C8922e.f29409a)
/* renamed from: com.one.cucumber.e.a.d */
/* loaded from: classes3.dex */
public class C8938d {
    @Column(isId = true, name = "id")

    /* renamed from: id */
    private int f29464id;
    @Column(name = C8917j.C8922e.f29413e, property = "unique")
    private String limitMovId;
    @Column(name = "mic")
    public String myInviteCode;
    @Column(name = "st")
    private long saveTime;

    public C8938d() {
    }

    public C8938d(int i, String str, long j, String str2) {
        this.f29464id = i;
        this.myInviteCode = str;
        this.saveTime = j;
        this.limitMovId = str2;
    }

    public int getId() {
        return this.f29464id;
    }

    public void setId(int i) {
        this.f29464id = i;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }

    public long getSaveTime() {
        return this.saveTime;
    }

    public void setSaveTime(long j) {
        this.saveTime = j;
    }

    public String getLimitMovId() {
        return this.limitMovId;
    }

    public void setLimitMovId(String str) {
        this.limitMovId = str;
    }
}
