package com.zhihu.matisse.internal.p456ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.ListPopupWindow;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CursorAdapter;
import android.widget.TextView;
import com.zhihu.matisse.C17369R;
import com.zhihu.matisse.internal.entity.Album;
import com.zhihu.matisse.internal.p455a.C17392f;

/* renamed from: com.zhihu.matisse.internal.ui.widget.a */
/* loaded from: classes5.dex */
public class C17425a {

    /* renamed from: a */
    private static final int f55446a = 6;

    /* renamed from: b */
    private CursorAdapter f55447b;

    /* renamed from: c */
    private TextView f55448c;

    /* renamed from: d */
    private ListPopupWindow f55449d;

    /* renamed from: e */
    private AdapterView.OnItemSelectedListener f55450e;

    public C17425a(@AbstractC0208af Context context) {
        this.f55449d = new ListPopupWindow(context, null, C17369R.attr.listPopupWindowStyle);
        this.f55449d.setModal(true);
        float f = context.getResources().getDisplayMetrics().density;
        this.f55449d.setContentWidth((int) (216.0f * f));
        this.f55449d.setHorizontalOffset((int) (16.0f * f));
        this.f55449d.setVerticalOffset((int) (f * (-48.0f)));
        this.f55449d.setOnItemClickListener(new AdapterView.OnItemClickListener() { // from class: com.zhihu.matisse.internal.ui.widget.a.1
            @Override // android.widget.AdapterView.OnItemClickListener
            public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
                C17425a.this.m18303b(adapterView.getContext(), i);
                if (C17425a.this.f55450e != null) {
                    C17425a.this.f55450e.onItemSelected(adapterView, view, i, j);
                }
            }
        });
    }

    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f55450e = onItemSelectedListener;
    }

    /* renamed from: a */
    public void m18309a(Context context, int i) {
        this.f55449d.setSelection(i);
        m18303b(context, i);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b */
    public void m18303b(Context context, int i) {
        this.f55449d.dismiss();
        Cursor cursor = this.f55447b.getCursor();
        cursor.moveToPosition(i);
        String a = Album.m18437a(cursor).m18438a(context);
        TextView textView = this.f55448c;
        if (textView != null) {
            if (textView.getVisibility() == 0) {
                this.f55448c.setText(a);
            } else if (C17392f.m18475a()) {
                this.f55448c.setAlpha(0.0f);
                this.f55448c.setVisibility(0);
                this.f55448c.setText(a);
                this.f55448c.animate().alpha(1.0f).setDuration(context.getResources().getInteger(17694722)).start();
            } else {
                this.f55448c.setVisibility(0);
                this.f55448c.setText(a);
            }
        }
    }

    /* renamed from: a */
    public void m18307a(CursorAdapter cursorAdapter) {
        this.f55449d.setAdapter(cursorAdapter);
        this.f55447b = cursorAdapter;
    }

    /* renamed from: a */
    public void m18306a(TextView textView) {
        this.f55448c = textView;
        Drawable drawable = this.f55448c.getCompoundDrawables()[2];
        TypedArray obtainStyledAttributes = this.f55448c.getContext().getTheme().obtainStyledAttributes(new int[]{C17369R.attr.c_album_element_color});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        drawable.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        this.f55448c.setVisibility(8);
        this.f55448c.setOnClickListener(new View.OnClickListener() { // from class: com.zhihu.matisse.internal.ui.widget.a.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                int dimensionPixelSize = view.getResources().getDimensionPixelSize(C17369R.dimen.album_item_height);
                C17425a.this.f55449d.setHeight(C17425a.this.f55447b.getCount() > 6 ? dimensionPixelSize * 6 : dimensionPixelSize * C17425a.this.f55447b.getCount());
                C17425a.this.f55449d.show();
            }
        });
        TextView textView2 = this.f55448c;
        textView2.setOnTouchListener(this.f55449d.createDragToOpenListener(textView2));
    }

    /* renamed from: a */
    public void m18308a(View view) {
        this.f55449d.setAnchorView(view);
    }
}
