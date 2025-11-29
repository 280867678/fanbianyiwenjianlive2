package p067e.slzhibo.library.ui.view.widget.matisse.internal.ui.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.database.Cursor;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.ListPopupWindow;
import android.view.View;
import android.widget.AdapterView;
import android.widget.CursorAdapter;
import android.widget.TextView;
import com.slzhibo.library.R$attr;
import com.slzhibo.library.R$dimen;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Album;
import p067e.slzhibo.library.ui.view.widget.matisse.internal.utils.Platform;

/* renamed from: e.t.a.h.f.k.w.e.c.b.a */
/* loaded from: classes2.dex */
public class AlbumsSpinner {

    /* renamed from: a */
    public CursorAdapter f19733a;

    /* renamed from: b */
    public TextView f19734b;

    /* renamed from: c */
    public ListPopupWindow f19735c;

    /* renamed from: d */
    public AdapterView.OnItemSelectedListener f19736d;

    /* compiled from: AlbumsSpinner.java */
    /* renamed from: e.t.a.h.f.k.w.e.c.b.a$a */
    /* loaded from: classes2.dex */
    public class C5917a implements AdapterView.OnItemClickListener {
        public C5917a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
            AlbumsSpinner.this.m2005a(adapterView.getContext(), i);
            if (AlbumsSpinner.this.f19736d != null) {
                AlbumsSpinner.this.f19736d.onItemSelected(adapterView, view, i, j);
            }
        }
    }

    /* compiled from: AlbumsSpinner.java */
    /* renamed from: e.t.a.h.f.k.w.e.c.b.a$b */
    /* loaded from: classes2.dex */
    public class View$OnClickListenerC5918b implements View.OnClickListener {
        public View$OnClickListenerC5918b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            int dimensionPixelSize = view.getResources().getDimensionPixelSize(R$dimen.fq_matisse_album_item_height);
            AlbumsSpinner.this.f19735c.setHeight(AlbumsSpinner.this.f19733a.getCount() > 6 ? dimensionPixelSize * 6 : dimensionPixelSize * AlbumsSpinner.this.f19733a.getCount());
            AlbumsSpinner.this.f19735c.show();
        }
    }

    public AlbumsSpinner(@NonNull Context context) {
        this.f19735c = new ListPopupWindow(context, null, R$attr.fq_listPopupWindowStyle);
        this.f19735c.setModal(true);
        float f = context.getResources().getDisplayMetrics().density;
        this.f19735c.setContentWidth((int) (216.0f * f));
        this.f19735c.setHorizontalOffset((int) (16.0f * f));
        this.f19735c.setVerticalOffset((int) (f * (-48.0f)));
        this.f19735c.setOnItemClickListener(new C5917a());
    }

    public void setOnItemSelectedListener(AdapterView.OnItemSelectedListener onItemSelectedListener) {
        this.f19736d = onItemSelectedListener;
    }

    /* renamed from: b */
    public void m1999b(Context context, int i) {
        this.f19735c.setSelection(i);
        m2005a(context, i);
    }

    /* renamed from: a */
    public final void m2005a(Context context, int i) {
        this.f19735c.dismiss();
        Cursor cursor = this.f19733a.getCursor();
        cursor.moveToPosition(i);
        String a = Album.m13804a(cursor).m13805a(context);
        if (this.f19734b.getVisibility() == 0) {
            this.f19734b.setText(a);
        } else if (Platform.m1977a()) {
            this.f19734b.setAlpha(0.0f);
            this.f19734b.setVisibility(0);
            this.f19734b.setText(a);
            this.f19734b.animate().alpha(1.0f).setDuration(context.getResources().getInteger(17694722)).start();
        } else {
            this.f19734b.setVisibility(0);
            this.f19734b.setText(a);
        }
    }

    /* renamed from: a */
    public void m2003a(CursorAdapter cursorAdapter) {
        this.f19735c.setAdapter(cursorAdapter);
        this.f19733a = cursorAdapter;
    }

    /* renamed from: a */
    public void m2002a(TextView textView) {
        this.f19734b = textView;
        Drawable drawable = this.f19734b.getCompoundDrawables()[2];
        TypedArray obtainStyledAttributes = this.f19734b.getContext().getTheme().obtainStyledAttributes(new int[]{R$attr.fq_album_element_color});
        int color = obtainStyledAttributes.getColor(0, 0);
        obtainStyledAttributes.recycle();
        drawable.setColorFilter(color, PorterDuff.Mode.SRC_IN);
        this.f19734b.setVisibility(8);
        this.f19734b.setOnClickListener(new View$OnClickListenerC5918b());
        TextView textView2 = this.f19734b;
        textView2.setOnTouchListener(this.f19735c.createDragToOpenListener(textView2));
    }

    /* renamed from: a */
    public void m2004a(View view) {
        this.f19735c.setAnchorView(view);
    }
}
