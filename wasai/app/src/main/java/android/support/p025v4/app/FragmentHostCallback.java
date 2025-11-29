package android.support.p025v4.app;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.os.Handler;
import android.support.p025v4.p033f.Preconditions;
import android.view.LayoutInflater;
import android.view.View;
import java.io.FileDescriptor;
import java.io.PrintWriter;

/* renamed from: android.support.v4.app.i */
/* loaded from: classes.dex */
public abstract class FragmentHostCallback<E> extends FragmentContainer {

    /* renamed from: a */
    private final Activity f1665a;

    /* renamed from: b */
    final LayoutInflater$Factory2C0264k f1666b;

    /* renamed from: c */
    private final Context f1667c;

    /* renamed from: d */
    private final Handler f1668d;

    /* renamed from: e */
    private final int f1669e;

    @Override // android.support.p025v4.app.FragmentContainer
    /* renamed from: a */
    public View mo24765a(int i) {
        return null;
    }

    /* renamed from: a */
    public void mo24761a(Fragment fVar, String[] strArr, int i) {
    }

    /* renamed from: a */
    public void mo24759a(String str, FileDescriptor fileDescriptor, PrintWriter printWriter, String[] strArr) {
    }

    @Override // android.support.p025v4.app.FragmentContainer
    /* renamed from: a */
    public boolean mo24766a() {
        return true;
    }

    /* renamed from: a */
    public boolean mo24764a(Fragment fVar) {
        return true;
    }

    /* renamed from: a */
    public boolean mo24760a(String str) {
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: b */
    public void mo24757b(Fragment fVar) {
    }

    /* renamed from: d */
    public void mo24756d() {
    }

    /* renamed from: e */
    public boolean mo24755e() {
        return true;
    }

    /* renamed from: g */
    public abstract E mo24753g();

    /* JADX INFO: Access modifiers changed from: package-private */
    public FragmentHostCallback(FragmentActivity fragmentActivity) {
        this(fragmentActivity, fragmentActivity, fragmentActivity.mHandler, 0);
    }

    FragmentHostCallback(Activity activity, Context context, Handler handler, int i) {
        this.f1666b = new LayoutInflater$Factory2C0264k();
        this.f1665a = activity;
        this.f1667c = (Context) Preconditions.m24264a(context, "context == null");
        this.f1668d = (Handler) Preconditions.m24264a(handler, "handler == null");
        this.f1669e = i;
    }

    /* renamed from: b */
    public LayoutInflater mo24758b() {
        return LayoutInflater.from(this.f1667c);
    }

    /* renamed from: a */
    public void mo24763a(Fragment fVar, Intent intent, int i, Bundle bundle) {
        if (i == -1) {
            this.f1667c.startActivity(intent);
            return;
        }
        throw new IllegalStateException("Starting activity with a requestCode requires a FragmentActivity host");
    }

    /* renamed from: a */
    public void mo24762a(Fragment fVar, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) throws IntentSender.SendIntentException {
        if (i == -1) {
            ActivityCompat.m24860a(this.f1665a, intentSender, i, intent, i2, i3, i4, bundle);
            return;
        }
        throw new IllegalStateException("Starting intent sender with a requestCode requires a FragmentActivity host");
    }

    /* renamed from: f */
    public int mo24754f() {
        return this.f1669e;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: h */
    public Activity m24752h() {
        return this.f1665a;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: i */
    public Context m24751i() {
        return this.f1667c;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: j */
    public Handler m24750j() {
        return this.f1668d;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: k */
    public LayoutInflater$Factory2C0264k m24749k() {
        return this.f1666b;
    }
}
