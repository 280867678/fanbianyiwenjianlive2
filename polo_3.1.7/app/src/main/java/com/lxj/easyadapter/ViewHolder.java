package com.lxj.easyadapter;

import android.content.Context;
import android.support.v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import g.i.b.b;
import g.i.b.d;
import kotlin.TypeCastException;

/* compiled from: ViewHolder.kt */
/* loaded from: classes.dex */
public final class ViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: c  reason: collision with root package name */
    public static final a f2829c = new a(null);

    /* renamed from: a  reason: collision with root package name */
    public final SparseArray<View> f2830a = new SparseArray<>();

    /* renamed from: b  reason: collision with root package name */
    public final View f2831b;

    /* compiled from: ViewHolder.kt */
    /* loaded from: classes.dex */
    public static final class a {
        public a() {
        }

        public final ViewHolder a(View view) {
            d.b(view, "itemView");
            return new ViewHolder(view);
        }

        public /* synthetic */ a(b bVar) {
            this();
        }

        public final ViewHolder a(Context context, ViewGroup viewGroup, int i2) {
            d.b(context, "context");
            d.b(viewGroup, "parent");
            View inflate = LayoutInflater.from(context).inflate(i2, viewGroup, false);
            d.a((Object) inflate, "itemView");
            return new ViewHolder(inflate);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolder(View view) {
        super(view);
        d.b(view, "convertView");
        this.f2831b = view;
    }

    public final View getConvertView() {
        return this.f2831b;
    }

    public final <T extends View> T getView(int i2) {
        T t = (T) this.f2830a.get(i2);
        if (t == null) {
            t = (T) this.f2831b.findViewById(i2);
            this.f2830a.put(i2, t);
        }
        if (t != null) {
            return t;
        }
        throw new TypeCastException("null cannot be cast to non-null type T");
    }

    public final ViewHolder setText(int i2, CharSequence charSequence) {
        d.b(charSequence, "text");
        ((TextView) getView(i2)).setText(charSequence);
        return this;
    }
}
