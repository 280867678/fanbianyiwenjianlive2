package com.one.cucumber.p282e.p283a;

import com.one.cucumber.constants.C8917j;
import org.xutils.p602db.annotation.Column;
import org.xutils.p602db.annotation.Table;

@Table(name = C8917j.C8920c.f29399a)
/* renamed from: com.one.cucumber.e.a.a */
/* loaded from: classes4.dex */
public class C8935a {
    @Column(isId = true, name = "id")

    /* renamed from: id */
    private int f29461id;
    @Column(name = C8917j.C8920c.f29402d)
    private String movId;
    @Column(name = "mic", property = "unique")
    public String myInviteCode;
    @Column(name = "st")
    private long saveTime;

    public C8935a() {
    }

    public C8935a(int i, String str, String str2, long j) {
        this.f29461id = i;
        this.myInviteCode = str;
        this.movId = str2;
        this.saveTime = j;
    }

    public int getId() {
        return this.f29461id;
    }

    public void setId(int i) {
        this.f29461id = i;
    }

    public String getMyInviteCode() {
        return this.myInviteCode;
    }

    public void setMyInviteCode(String str) {
        this.myInviteCode = str;
    }

    public String getMovId() {
        return this.movId;
    }

    public void setMovId(String str) {
        this.movId = str;
    }

    public long getSaveTime() {
        return this.saveTime;
    }

    public void setSaveTime(long j) {
        this.saveTime = j;
    }
}
