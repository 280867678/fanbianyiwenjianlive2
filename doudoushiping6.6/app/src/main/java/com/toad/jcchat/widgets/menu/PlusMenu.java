package com.toad.jcchat.widgets.menu;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.toad.jcchat.C13465R;

/* loaded from: classes5.dex */
public class PlusMenu extends RelativeLayout {

    /* renamed from: a */
    private Context f48633a;

    /* renamed from: b */
    private TextView f48634b;

    /* renamed from: c */
    private RelativeLayout f48635c;

    /* renamed from: d */
    private View.OnClickListener f48636d;

    public PlusMenu(Context context) {
        super(context);
        this.f48633a = context;
        LayoutInflater.from(context).inflate(C13465R.C13469layout.jcchat_menu_plus, this);
    }
}
