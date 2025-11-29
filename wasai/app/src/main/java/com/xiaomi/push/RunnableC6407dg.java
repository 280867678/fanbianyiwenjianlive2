package com.xiaomi.push;

import android.util.Log;
import android.util.Pair;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.xiaomi.push.dg */
/* loaded from: classes2.dex */
public class RunnableC6407dg implements Runnable {

    /* renamed from: a */
    final /* synthetic */ C6406df f24260a;

    /* renamed from: a */
    final /* synthetic */ String f24261a;

    /* renamed from: a */
    final /* synthetic */ Throwable f24262a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public RunnableC6407dg(C6406df dfVar, String str, Throwable th) {
        this.f24260a = dfVar;
        this.f24261a = str;
        this.f24262a = th;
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
        list = C6406df.f24255a;
        simpleDateFormat = C6406df.f24254a;
        str = this.f24260a.f24258b;
        list.add(new Pair(String.format("%1$s %2$s %3$s ", simpleDateFormat.format(new Date()), str, this.f24261a), this.f24262a));
        list2 = C6406df.f24255a;
        if (list2.size() > 20000) {
            list3 = C6406df.f24255a;
            int size = (list3.size() - 20000) + 50;
            for (int i = 0; i < size; i++) {
                try {
                    list5 = C6406df.f24255a;
                    if (list5.size() > 0) {
                        list6 = C6406df.f24255a;
                        list6.remove(0);
                    }
                } catch (IndexOutOfBoundsException unused) {
                }
            }
            list4 = C6406df.f24255a;
            simpleDateFormat2 = C6406df.f24254a;
            str4 = this.f24260a.f24258b;
            list4.add(new Pair(String.format("%1$s %2$s %3$s ", simpleDateFormat2.format(new Date()), str4, "flush " + size + " lines logs."), null));
        }
        try {
            if (!C6294aa.m2701d()) {
                str3 = this.f24260a.f24258b;
                Log.w(str3, "SDCard is unavailable.");
                return;
            }
            this.f24260a.m2280a();
        } catch (Exception e) {
            str2 = this.f24260a.f24258b;
            Log.e(str2, "", e);
        }
    }
}
