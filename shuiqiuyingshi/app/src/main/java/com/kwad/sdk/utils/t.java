package com.kwad.sdk.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;
import com.kwad.sdk.R;
import com.kwad.sdk.api.loader.Wrapper;

/* loaded from: classes6.dex */
public final class t {

    /* renamed from: a  reason: collision with root package name */
    private static Handler f3780a = new Handler(Looper.getMainLooper());

    /* renamed from: b  reason: collision with root package name */
    private static volatile boolean f3781b = false;

    public static void a(Context context, String str) {
        b(context, str, R.layout.ksad_content_alliance_toast_2);
    }

    public static void a(Context context, String str, int i) {
        if (!com.kwad.b.kwai.a.d.booleanValue()) {
            return;
        }
        View inflate = LayoutInflater.from(context).inflate(R.layout.ksad_content_alliance_toast, (ViewGroup) null);
        ((TextView) inflate.findViewById(R.id.ksad_message_toast_txt)).setText(str);
        Toast toast = new Toast(context);
        toast.setGravity(17, 0, 0);
        toast.setDuration(0);
        toast.setView(inflate);
        toast.show();
    }

    private static void a(Context context, String str, int i, long j) {
        if (com.kwad.b.kwai.a.d.booleanValue() && !f3781b) {
            f3781b = true;
            View inflate = Wrapper.wrapInflaterIfNeed(LayoutInflater.from(context)).inflate(i, (ViewGroup) null);
            ((TextView) inflate.findViewById(R.id.ksad_message_toast_txt)).setText(str);
            Toast toast = new Toast(context.getApplicationContext());
            toast.setGravity(17, 0, 0);
            toast.setDuration(0);
            toast.setView(inflate);
            toast.show();
            f3780a.postDelayed(new Runnable() { // from class: com.kwad.sdk.utils.t.1
                @Override // java.lang.Runnable
                public final void run() {
                    boolean unused = t.f3781b = false;
                }
            }, j);
        }
    }

    public static void a(Context context, String str, long j) {
        a(context, str, R.layout.ksad_content_alliance_toast_2, 0L);
    }

    private static void b(Context context, String str, int i) {
        a(context, str, i, 800L);
    }

    public static void b(Context context, String str, long j) {
        a(context, str, R.layout.ksad_toast_corner, 0L);
    }
}
