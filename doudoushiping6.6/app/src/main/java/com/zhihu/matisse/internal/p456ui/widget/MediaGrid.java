package com.zhihu.matisse.internal.p456ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.support.p022v7.widget.RecyclerView;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.zhihu.matisse.C17369R;
import com.zhihu.matisse.internal.entity.C17402c;
import com.zhihu.matisse.internal.entity.Item;

/* renamed from: com.zhihu.matisse.internal.ui.widget.MediaGrid */
/* loaded from: classes5.dex */
public class MediaGrid extends SquareFrameLayout implements View.OnClickListener {

    /* renamed from: a */
    private ImageView f55429a;

    /* renamed from: b */
    private CheckView f55430b;

    /* renamed from: c */
    private ImageView f55431c;

    /* renamed from: d */
    private TextView f55432d;

    /* renamed from: e */
    private Item f55433e;

    /* renamed from: f */
    private C17424b f55434f;

    /* renamed from: g */
    private AbstractC17423a f55435g;

    /* renamed from: com.zhihu.matisse.internal.ui.widget.MediaGrid$a */
    /* loaded from: classes5.dex */
    public interface AbstractC17423a {
        /* renamed from: a */
        void mo18312a(ImageView imageView, Item item, RecyclerView.ViewHolder viewHolder);

        /* renamed from: a */
        void mo18311a(CheckView checkView, Item item, RecyclerView.ViewHolder viewHolder);
    }

    public MediaGrid(Context context) {
        super(context);
        m18319a(context);
    }

    public MediaGrid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        m18319a(context);
    }

    /* renamed from: a */
    private void m18319a(Context context) {
        LayoutInflater.from(context).inflate(C17369R.C17373layout.media_grid_content, (ViewGroup) this, true);
        this.f55429a = (ImageView) findViewById(C17369R.C17372id.media_thumbnail);
        this.f55430b = (CheckView) findViewById(C17369R.C17372id.check_view);
        this.f55431c = (ImageView) findViewById(C17369R.C17372id.gif);
        this.f55432d = (TextView) findViewById(C17369R.C17372id.video_duration);
        this.f55429a.setOnClickListener(this);
        this.f55430b.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC17423a aVar = this.f55435g;
        if (aVar != null) {
            ImageView imageView = this.f55429a;
            if (view == imageView) {
                aVar.mo18312a(imageView, this.f55433e, this.f55434f.f55439d);
                return;
            }
            CheckView checkView = this.f55430b;
            if (view == checkView) {
                aVar.mo18311a(checkView, this.f55433e, this.f55434f.f55439d);
            }
        }
    }

    /* renamed from: a */
    public void m18317a(C17424b bVar) {
        this.f55434f = bVar;
    }

    /* renamed from: a */
    public void m18318a(Item item) {
        this.f55433e = item;
        m18316b();
        m18315c();
        m18314d();
        m18313e();
    }

    public Item getMedia() {
        return this.f55433e;
    }

    /* renamed from: b */
    private void m18316b() {
        this.f55431c.setVisibility(this.f55433e.m18425d() ? 0 : 8);
    }

    /* renamed from: c */
    private void m18315c() {
        this.f55430b.setCountable(this.f55434f.f55438c);
    }

    public void setCheckEnabled(boolean z) {
        this.f55430b.setEnabled(z);
    }

    public void setCheckedNum(int i) {
        this.f55430b.setCheckedNum(i);
    }

    public void setChecked(boolean z) {
        this.f55430b.setChecked(z);
    }

    /* renamed from: d */
    private void m18314d() {
        if (this.f55433e.m18425d()) {
            C17402c.m18420a().f55268p.mo18530b(getContext(), this.f55434f.f55436a, this.f55434f.f55437b, this.f55429a, this.f55433e.m18429a());
        } else {
            C17402c.m18420a().f55268p.mo18532a(getContext(), this.f55434f.f55436a, this.f55434f.f55437b, this.f55429a, this.f55433e.m18429a());
        }
    }

    /* renamed from: e */
    private void m18313e() {
        if (this.f55433e.m18424e()) {
            this.f55432d.setVisibility(0);
            this.f55432d.setText(DateUtils.formatElapsedTime(this.f55433e.f55243g / 1000));
            return;
        }
        this.f55432d.setVisibility(8);
    }

    public void setOnMediaGridClickListener(AbstractC17423a aVar) {
        this.f55435g = aVar;
    }

    /* renamed from: a */
    public void m18320a() {
        this.f55435g = null;
    }

    /* renamed from: com.zhihu.matisse.internal.ui.widget.MediaGrid$b */
    /* loaded from: classes5.dex */
    public static class C17424b {

        /* renamed from: a */
        int f55436a;

        /* renamed from: b */
        Drawable f55437b;

        /* renamed from: c */
        boolean f55438c;

        /* renamed from: d */
        RecyclerView.ViewHolder f55439d;

        public C17424b(int i, Drawable drawable, boolean z, RecyclerView.ViewHolder viewHolder) {
            this.f55436a = i;
            this.f55437b = drawable;
            this.f55438c = z;
            this.f55439d = viewHolder;
        }
    }
}
