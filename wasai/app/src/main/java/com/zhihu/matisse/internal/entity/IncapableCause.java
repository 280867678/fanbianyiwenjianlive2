package com.zhihu.matisse.internal.entity;

import android.content.Context;
import android.support.p025v4.app.FragmentActivity;
import android.widget.Toast;
import com.zhihu.matisse.internal.p453ui.widget.IncapableDialog;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

/* loaded from: classes2.dex */
public class IncapableCause {
    public static final int DIALOG = 1;
    public static final int NONE = 2;
    public static final int TOAST = 0;
    private int mForm;
    private String mMessage;
    private String mTitle;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Form {
    }

    public IncapableCause(String str) {
        this.mForm = 0;
        this.mMessage = str;
    }

    public IncapableCause(String str, String str2) {
        this.mForm = 0;
        this.mTitle = str;
        this.mMessage = str2;
    }

    public IncapableCause(int i, String str) {
        this.mForm = 0;
        this.mForm = i;
        this.mMessage = str;
    }

    public IncapableCause(int i, String str, String str2) {
        this.mForm = 0;
        this.mForm = i;
        this.mTitle = str;
        this.mMessage = str2;
    }

    public static void handleCause(Context context, IncapableCause incapableCause) {
        if (incapableCause != null) {
            switch (incapableCause.mForm) {
                case 1:
                    IncapableDialog.newInstance(incapableCause.mTitle, incapableCause.mMessage).show(((FragmentActivity) context).getSupportFragmentManager(), IncapableDialog.class.getName());
                    return;
                case 2:
                    return;
                default:
                    Toast.makeText(context, incapableCause.mMessage, 0).show();
                    return;
            }
        }
    }
}
