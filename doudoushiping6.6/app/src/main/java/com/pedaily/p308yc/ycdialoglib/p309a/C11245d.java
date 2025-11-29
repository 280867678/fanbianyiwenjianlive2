package com.pedaily.p308yc.ycdialoglib.p309a;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.support.p019v4.content.ContextCompat;
import android.support.p019v4.graphics.drawable.DrawableCompat;
import android.support.p022v7.widget.RecyclerView;
import android.text.TextUtils;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.pedaily.p308yc.ycdialoglib.C11235R;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* JADX INFO: Access modifiers changed from: package-private */
/* renamed from: com.pedaily.yc.ycdialoglib.a.d */
/* loaded from: classes4.dex */
public class C11245d extends RecyclerView.Adapter<RecyclerView.ViewHolder> {

    /* renamed from: a */
    private static final int f38449a = 0;

    /* renamed from: b */
    private static final int f38450b = 1;

    /* renamed from: c */
    private List<C11244c> f38451c = Collections.emptyList();

    /* renamed from: d */
    private AbstractC11251e f38452d;

    /* renamed from: e */
    private int f38453e;

    /* renamed from: f */
    private int f38454f;

    /* renamed from: g */
    private Context f38455g;

    /* renamed from: h */
    private int f38456h;

    /* renamed from: i */
    private int f38457i;

    /* renamed from: j */
    private int f38458j;

    /* renamed from: k */
    private int f38459k;

    /* renamed from: l */
    private int f38460l;

    /* JADX INFO: Access modifiers changed from: package-private */
    public C11245d(Context context, List<C11244c> list, int i, int i2) {
        m34173a(list);
        this.f38455g = context;
        this.f38454f = i;
        this.f38453e = i2;
        this.f38456h = context.getResources().getDimensionPixelSize(C11235R.dimen.app_normal_margin);
        this.f38457i = context.getResources().getDimensionPixelSize(C11235R.dimen.app_tiny_margin);
        this.f38458j = context.getResources().getDimensionPixelSize(C11235R.dimen.app_normal_margin);
        this.f38459k = context.getResources().getDimensionPixelSize(C11235R.dimen.bottom_dialog_top_icon);
        this.f38460l = context.getResources().getDimensionPixelSize(C11235R.dimen.bottom_dialog_left_icon);
    }

    /* renamed from: a */
    private void m34173a(List<C11244c> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.f38451c = list;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void setItemClick(AbstractC11251e eVar) {
        this.f38452d = eVar;
    }

    /* renamed from: a */
    public void m34177a(int i) {
        this.f38453e = i;
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public void m34172b(int i) {
        this.f38454f = i;
        notifyDataSetChanged();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (this.f38454f == 1) {
            return new C11250b(new LinearLayout(viewGroup.getContext()));
        }
        if (this.f38453e == 0) {
            return new C11250b(new LinearLayout(viewGroup.getContext()));
        }
        return new C11249a(new LinearLayout(viewGroup.getContext()));
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        final C11244c cVar = this.f38451c.get(i);
        if (this.f38454f == 1) {
            C11250b bVar = (C11250b) viewHolder;
            bVar.f38470b.setText(cVar.m34179b());
            bVar.f38470b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bVar.m34162a(cVar.m34178c()), (Drawable) null, (Drawable) null);
            bVar.f38470b.setOnClickListener(new View.OnClickListener() { // from class: com.pedaily.yc.ycdialoglib.a.d.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C11245d.this.f38452d != null) {
                        C11245d.this.f38452d.m34159a(cVar);
                    }
                }
            });
        } else if (this.f38453e == 0) {
            C11250b bVar2 = (C11250b) viewHolder;
            bVar2.f38470b.setText(cVar.m34179b());
            bVar2.f38470b.setCompoundDrawablesWithIntrinsicBounds((Drawable) null, bVar2.m34162a(cVar.m34178c()), (Drawable) null, (Drawable) null);
            bVar2.f38470b.setOnClickListener(new View.OnClickListener() { // from class: com.pedaily.yc.ycdialoglib.a.d.2
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C11245d.this.f38452d != null) {
                        C11245d.this.f38452d.m34159a(cVar);
                    }
                }
            });
        } else {
            C11249a aVar = (C11249a) viewHolder;
            aVar.f38468b.setText(cVar.m34179b());
            aVar.f38468b.setCompoundDrawablesWithIntrinsicBounds(aVar.m34165a(cVar.m34178c()), (Drawable) null, (Drawable) null, (Drawable) null);
            aVar.f38468b.setOnClickListener(new View.OnClickListener() { // from class: com.pedaily.yc.ycdialoglib.a.d.3
                @Override // android.view.View.OnClickListener
                public void onClick(View view) {
                    if (C11245d.this.f38452d != null) {
                        C11245d.this.f38452d.m34159a(cVar);
                    }
                }
            });
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f38451c.size();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public int m34176a(Context context) {
        return context.getResources().getDisplayMetrics().widthPixels;
    }

    /* renamed from: com.pedaily.yc.ycdialoglib.a.d$b */
    /* loaded from: classes4.dex */
    private class C11250b extends RecyclerView.ViewHolder {

        /* renamed from: b */
        private TextView f38470b;

        C11250b(View view) {
            super(view);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            layoutParams.width = C11245d.this.m34176a(C11245d.this.f38455g) / 5;
            this.f38470b = new TextView(view.getContext());
            this.f38470b.setLayoutParams(layoutParams);
            this.f38470b.setMaxLines(1);
            this.f38470b.setEllipsize(TextUtils.TruncateAt.END);
            this.f38470b.setGravity(17);
            this.f38470b.setTextColor(ContextCompat.getColor(view.getContext(), C11235R.color.gray_dark));
            this.f38470b.setTextSize(0, C11245d.this.f38455g.getResources().getDimension(C11235R.dimen.app_normal_margin));
            this.f38470b.setCompoundDrawablePadding(C11245d.this.f38457i);
            this.f38470b.setPadding(0, C11245d.this.f38456h, 0, C11245d.this.f38456h);
            TypedValue typedValue = new TypedValue();
            view.getContext().getTheme().resolveAttribute(16843534, typedValue, true);
            this.f38470b.setBackgroundResource(typedValue.resourceId);
            ((LinearLayout) view).addView(this.f38470b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public Drawable m34162a(Drawable drawable) {
            if (drawable == null) {
                return null;
            }
            Drawable bitmapDrawable = new BitmapDrawable(C11245d.this.f38455g.getResources(), Bitmap.createScaledBitmap(((BitmapDrawable) drawable).getBitmap(), C11245d.this.f38459k, C11245d.this.f38459k, true));
            Drawable.ConstantState constantState = bitmapDrawable.getConstantState();
            if (constantState != null) {
                bitmapDrawable = constantState.newDrawable().mutate();
            }
            return DrawableCompat.wrap(bitmapDrawable);
        }
    }

    /* renamed from: com.pedaily.yc.ycdialoglib.a.d$a */
    /* loaded from: classes4.dex */
    private class C11249a extends RecyclerView.ViewHolder {

        /* renamed from: b */
        private TextView f38468b;

        C11249a(View view) {
            super(view);
            ViewGroup.LayoutParams layoutParams = new ViewGroup.LayoutParams(-1, -2);
            view.setLayoutParams(layoutParams);
            this.f38468b = new TextView(view.getContext());
            this.f38468b.setLayoutParams(layoutParams);
            this.f38468b.setMaxLines(1);
            this.f38468b.setEllipsize(TextUtils.TruncateAt.END);
            this.f38468b.setGravity(16);
            this.f38468b.setTextColor(ContextCompat.getColor(view.getContext(), C11235R.color.gray_black));
            this.f38468b.setTextSize(0, C11245d.this.f38455g.getResources().getDimension(C11235R.dimen.app_normal_margin));
            this.f38468b.setCompoundDrawablePadding(C11245d.this.f38458j);
            this.f38468b.setPadding(C11245d.this.f38456h, C11245d.this.f38456h, C11245d.this.f38456h, C11245d.this.f38456h);
            TypedValue typedValue = new TypedValue();
            view.getContext().getTheme().resolveAttribute(16843534, typedValue, true);
            this.f38468b.setBackgroundResource(typedValue.resourceId);
            ((LinearLayout) view).addView(this.f38468b);
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public Drawable m34165a(Drawable drawable) {
            if (drawable == null) {
                return null;
            }
            Drawable bitmapDrawable = new BitmapDrawable(C11245d.this.f38455g.getResources(), Bitmap.createScaledBitmap(((BitmapDrawable) drawable).getBitmap(), C11245d.this.f38460l, C11245d.this.f38460l, true));
            Drawable.ConstantState constantState = bitmapDrawable.getConstantState();
            if (constantState != null) {
                bitmapDrawable = constantState.newDrawable().mutate();
            }
            return DrawableCompat.wrap(bitmapDrawable);
        }
    }
}
