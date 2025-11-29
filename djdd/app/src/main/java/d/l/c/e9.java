package d.l.c;

import android.content.Context;
import android.content.SharedPreferences;

/* loaded from: classes.dex */
class e9 implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    final /* synthetic */ String f10195a;

    /* renamed from: b  reason: collision with root package name */
    final /* synthetic */ String f10196b;

    /* renamed from: c  reason: collision with root package name */
    final /* synthetic */ String f10197c;

    /* renamed from: d  reason: collision with root package name */
    final /* synthetic */ d9 f10198d;

    /* JADX INFO: Access modifiers changed from: package-private */
    public e9(d9 d9Var, String str, String str2, String str3) {
        this.f10198d = d9Var;
        this.f10195a = str;
        this.f10196b = str2;
        this.f10197c = str3;
    }

    @Override // java.lang.Runnable
    public void run() {
        Context context;
        context = this.f10198d.f10163a;
        SharedPreferences.Editor edit = context.getSharedPreferences(this.f10195a, 4).edit();
        edit.putString(this.f10196b, this.f10197c);
        edit.commit();
    }
}
