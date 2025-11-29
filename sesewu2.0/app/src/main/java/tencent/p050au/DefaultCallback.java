package tencent.p050au;

import tencent.p050au.EasyImage;
import tencent.p703vs.C5964j;

/* renamed from: tencent.au.b */
/* loaded from: classes.dex */
public abstract class DefaultCallback implements EasyImage.AbstractC0975c {
    @Override // tencent.p050au.EasyImage.AbstractC0975c
    /* renamed from: a */
    public void mo9826a(Throwable th, MediaSource gVar) {
        C5964j.m2153e(th, "error");
        C5964j.m2153e(gVar, "source");
    }

    @Override // tencent.p050au.EasyImage.AbstractC0975c
    /* renamed from: c */
    public void mo9825c(MediaSource gVar) {
        C5964j.m2153e(gVar, "source");
    }
}
