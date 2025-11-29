package com.toad.jcchat.bean;

import co.tinode.tinodesdk.model.DefaultUser;
import java.util.HashMap;
import java.util.UUID;
import p477jc.imui.commons.models.IMessage;
import p477jc.imui.commons.models.IUser;

/* renamed from: com.toad.jcchat.bean.a */
/* loaded from: classes5.dex */
public class C13602a implements IMessage {

    /* renamed from: b */
    private String f47301b;

    /* renamed from: c */
    private String f47302c;

    /* renamed from: d */
    private int f47303d;

    /* renamed from: e */
    private IUser f47304e;

    /* renamed from: f */
    private String f47305f;

    /* renamed from: g */
    private long f47306g;

    /* renamed from: h */
    private String f47307h;

    /* renamed from: i */
    private IMessage.MessageStatus f47308i = IMessage.MessageStatus.CREATED;

    /* renamed from: a */
    private long f47300a = UUID.randomUUID().getLeastSignificantBits();

    public C13602a(String str, int i) {
        this.f47301b = str;
        this.f47303d = i;
    }

    /* renamed from: a */
    public long m25926a() {
        return this.f47300a;
    }

    /* renamed from: a */
    public void m25925a(int i) {
        if (i < 0 || i > 12) {
            this.f47303d = i;
            return;
        }
        throw new IllegalArgumentException("Message type should not take the value between 0 and 12");
    }

    /* renamed from: a */
    public void m25924a(long j) {
        this.f47306g = j;
    }

    /* renamed from: a */
    public void m25923a(String str) {
        this.f47305f = str;
    }

    /* renamed from: a */
    public void m25922a(IMessage.MessageStatus messageStatus) {
        this.f47308i = messageStatus;
    }

    /* renamed from: a */
    public void m25921a(IUser iUser) {
        this.f47304e = iUser;
    }

    /* renamed from: b */
    public void m25920b(String str) {
        this.f47307h = str;
    }

    /* renamed from: c */
    public void m25919c(String str) {
        this.f47302c = str;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public long getDuration() {
        return this.f47306g;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public HashMap<String, String> getExtras() {
        return null;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public IUser getFromUser() {
        IUser iUser = this.f47304e;
        return iUser == null ? new DefaultUser("0", "user1", null) : iUser;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public String getMediaFilePath() {
        return this.f47305f;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public IMessage.MessageStatus getMessageStatus() {
        return this.f47308i;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public String getMsgId() {
        return String.valueOf(this.f47300a);
    }

    @Override // p477jc.imui.commons.models.IMessage
    public String getProgress() {
        return this.f47307h;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public String getText() {
        return this.f47301b;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public String getTimeString() {
        return this.f47302c;
    }

    @Override // p477jc.imui.commons.models.IMessage
    public int getType() {
        return this.f47303d;
    }
}
