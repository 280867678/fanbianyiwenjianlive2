package com.xiaomi.push;

import android.util.Log;
import android.util.Pair;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.cm */
/* loaded from: classes3.dex */
public class RunnableC16860cm implements Runnable {

    /* renamed from: a */
    final /* synthetic */ String f52921a;

    /* renamed from: b */
    final /* synthetic */ Throwable f52922b;

    /* renamed from: c */
    final /* synthetic */ C16859cl f52923c;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC16860cm(C16859cl clVar, String str, Throwable th) {
        this.f52923c = clVar;
        this.f52921a = str;
        this.f52922b = th;
    }

    @Override // java.lang.Runnable
    public void run() {
        List list;
        SimpleDateFormat simpleDateFormat;
        String str;
        List list2;
        String str2;
        String str3;
        List list3;
        List list4;
        SimpleDateFormat simpleDateFormat2;
        String str4;
        List list5;
        List list6;
        list = C16859cl.f52916f;
        simpleDateFormat = C16859cl.f52915b;
        str = this.f52923c.f52917c;
        list.add(new Pair(String.format("%1$s %2$s %3$s ", simpleDateFormat.format(new Date()), str, this.f52921a), this.f52922b));
        list2 = C16859cl.f52916f;
        if (list2.size() > 20000) {
            list3 = C16859cl.f52916f;
            int size = (list3.size() - 20000) + 50;
            for (int i = 0; i < size; i++) {
                try {
                    list5 = C16859cl.f52916f;
                    if (list5.size() > 0) {
                        list6 = C16859cl.f52916f;
                        list6.remove(0);
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            list4 = C16859cl.f52916f;
            simpleDateFormat2 = C16859cl.f52915b;
            str4 = this.f52923c.f52917c;
            list4.add(new Pair(String.format("%1$s %2$s %3$s ", simpleDateFormat2.format(new Date()), str4, "flush " + size + " lines logs."), null));
        }
        try {
            if (!C16808b.m21321d()) {
                str3 = this.f52923c.f52917c;
                Log.w(str3, "SDCard is unavailable.");
                return;
            }
            this.f52923c.m21109c();
        } catch (Exception e) {
            str2 = this.f52923c.f52917c;
            Log.e(str2, "", e);
        }
    }
}
