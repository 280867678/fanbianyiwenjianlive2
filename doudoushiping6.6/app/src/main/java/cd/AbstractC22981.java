package cd;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Bundle;
import android.support.p022v7.app.ActionBar;
import android.support.p022v7.widget.Toolbar;
import android.util.AttributeSet;
import android.util.Log;
import android.view.MenuInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import rxc.internal.operators.CryptoBox;

/* renamed from: cd.̗̙̗̙̙̗  reason: contains not printable characters */
/* loaded from: classes6.dex */
public abstract class AbstractC22981 {
    public static final int FEATURE_ACTION_MODE_OVERLAY = 10;
    public static final int MODE_NIGHT_AUTO = 0;
    public static final int MODE_NIGHT_NO = 1;
    public static final int MODE_NIGHT_YES = 2;
    static final String TAG = "AppCompatDelegate";

    /* renamed from: ̖̗̖̖̙̖  reason: not valid java name and contains not printable characters */
    public static final int f69700 = 108;

    /* renamed from: ̖̗̙̗̙̖  reason: not valid java name and contains not printable characters */
    public static final int f69701 = 109;

    /* renamed from: ̖̙̗̗̖̖  reason: not valid java name and contains not printable characters */
    public static final int f69702 = -1;

    /* renamed from: ̙̗̖̖̗̗  reason: not valid java name and contains not printable characters */
    private static boolean f69703 = false;

    /* renamed from: ̙̗̙̙̗̗  reason: not valid java name and contains not printable characters */
    private static int f69704 = -1;

    /* renamed from: ̙̗̙̙̗̙  reason: not valid java name and contains not printable characters */
    static final int f69705 = -100;

    public abstract void addContentView(View view, ViewGroup.LayoutParams layoutParams);

    @AbstractC22926
    public abstract <T extends View> T findViewById(@AbstractC22559 int i);

    public abstract MenuInflater getMenuInflater();

    public abstract void invalidateOptionsMenu();

    public abstract void onConfigurationChanged(Configuration configuration);

    public abstract void onCreate(Bundle bundle);

    public abstract void onDestroy();

    public abstract void onPostCreate(Bundle bundle);

    public abstract void onPostResume();

    public abstract void onSaveInstanceState(Bundle bundle);

    public abstract void onStart();

    public abstract void onStop();

    public abstract boolean requestWindowFeature(int i);

    public abstract void setContentView(@AbstractC22650 int i);

    public abstract void setContentView(View view);

    public abstract void setContentView(View view, ViewGroup.LayoutParams layoutParams);

    public abstract void setTitle(@AbstractC22926 CharSequence charSequence);

    /* renamed from: ̖̖̖̙ */
    public abstract void mo73380(int i);

    /* renamed from: ̖̖̙̙  reason: not valid java name and contains not printable characters */
    public abstract boolean m73446(int i);

    /* renamed from: ̖̙̗̖̗ */
    public abstract boolean mo73382();

    /* renamed from: ̖̙̗̖̙  reason: not valid java name and contains not printable characters */
    public abstract void m73447();

    /* renamed from: ̖̙̗̗̙ */
    public abstract boolean mo73383();

    @AbstractC22926
    /* renamed from: ̖̙̙̖̖ */
    public abstract ActionBar mo73384();

    /* renamed from: ̗ */
    public abstract View m68726(@AbstractC22926 View view, String str, @AbstractC22905 Context context, @AbstractC22905 AttributeSet attributeSet);

    /* renamed from: ̗ */
    public abstract void m68727(@AbstractC22926 Toolbar toolbar);

    /* renamed from: ̗̗̖ */
    public abstract void mo73385(boolean z);

    @AbstractC22926
    /* renamed from: ̗̙ */
    public abstract AbstractC22849 m68725(@AbstractC22905 AbstractC22848 r1);

    @AbstractC22926
    /* renamed from: ̙̖̖̙̖ */
    public abstract AbstractC22947 mo73386();

    /* renamed from: ̗ */
    public static AbstractC22981 m68730(Activity activity, AbstractC22982 r2) {
        return m68728(activity, activity.getWindow(), r2);
    }

    /* renamed from: ̗ */
    public static AbstractC22981 m68729(Dialog dialog, AbstractC22982 r2) {
        return m68728(dialog.getContext(), dialog.getWindow(), r2);
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [cd.̗̙̗̙̙̗, cd.̗̙̖̖̙̗] */
    /* JADX WARN: Type inference failed for: r0v3, types: [cd.̗̙̗̙̙̗, cd.̗̙̖̗̖̖] */
    /* JADX WARN: Type inference failed for: r0v4, types: [cd.̗̙̖̖̗̖, cd.̗̙̗̙̙̗] */
    /* renamed from: ̗ */
    private static AbstractC22981 m68728(Context context, Window window, AbstractC22982 r4) {
        if (Build.VERSION.SDK_INT >= 24) {
            return new C22910(context, window, r4);
        }
        if (Build.VERSION.SDK_INT >= 23) {
            return new C22919(context, window, r4);
        }
        return new C22915(context, window, r4);
    }

    /* renamed from: ̖̙̙̗  reason: not valid java name and contains not printable characters */
    public static void m73443(int i) {
        switch (i) {
            case -1:
            case 0:
            case 1:
            case 2:
                f69704 = i;
                return;
            default:
                Log.d(CryptoBox.decrypt("8B3DC8AF4D499A70E80F0F06699ED885BE9BA87D16C1DE90"), CryptoBox.decrypt("92B3DE06BCF1EAB1C674B26C3819BA5C96E675214BDD7FC713B58D63BA72AA4E9405E79A46DC59B721DE73C5B408DCBE6073DAEC4D50CC0B"));
                return;
        }
    }

    /* renamed from: ̙̖̙̙̖  reason: not valid java name and contains not printable characters */
    public static int m73444() {
        return f69704;
    }

    /* renamed from: ̙̙̙  reason: not valid java name and contains not printable characters */
    public static void m73445(boolean z) {
        f69703 = z;
    }

    /* renamed from: ̖̙̗̖̖  reason: not valid java name and contains not printable characters */
    public static boolean m73442() {
        return f69703;
    }
}
