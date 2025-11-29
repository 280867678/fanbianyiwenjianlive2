package com.lxj.easyadapter;

import android.content.Context;
import android.support.p004v7.widget.RecyclerView;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import kotlin.TypeCastException;
import p509g.p514i.p516b.DefaultConstructorMarker;
import p509g.p514i.p516b.Intrinsics;

/* compiled from: ViewHolder.kt */
/* loaded from: classes.dex */
public final class ViewHolder extends RecyclerView.ViewHolder {

    /* renamed from: c */
    public static final C1725a f4030c = new C1725a(null);

    /* renamed from: a */
    public final SparseArray<View> f4031a = new SparseArray<>();

    /* renamed from: b */
    public final View f4032b;

    /* compiled from: ViewHolder.kt */
    /* renamed from: com.lxj.easyadapter.ViewHolder$a */
    /* loaded from: classes.dex */
    public static final class C1725a {
        public C1725a() {
        }

        /* renamed from: a */
        public final ViewHolder m18667a(View view) {
            Intrinsics.m373b(view, "itemView");
            return new ViewHolder(view);
        }

        public /* synthetic */ C1725a(DefaultConstructorMarker bVar) {
            this();
        }

        /* renamed from: a */
        public final ViewHolder m18668a(Context context, ViewGroup viewGroup, int i) {
            Intrinsics.m373b(context, "context");
            Intrinsics.m373b(viewGroup, "parent");
            View inflate = LayoutInflater.from(context).inflate(i, viewGroup, false);
            Intrinsics.m377a((Object) inflate, "itemView");
            return new ViewHolder(inflate);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ViewHolder(View view) {
        super(view);
        Intrinsics.m373b(view, "convertView");
        this.f4032b = view;
    }

    public final View getConvertView() {
        return this.f4032b;
    }

    public final <T extends View> T getView(int i) {
        T t = (T) this.f4031a.get(i);
        if (t == null) {
            t = (T) this.f4032b.findViewById(i);
            this.f4031a.put(i, t);
        }
        if (t != null) {
            return t;
        }
        throw new TypeCastException("null cannot be cast to non-null type T");
    }

    public final ViewHolder setText(int i, CharSequence charSequence) {
        Intrinsics.m373b(charSequence, "text");
        ((TextView) getView(i)).setText(charSequence);
        return this;
    }
}
