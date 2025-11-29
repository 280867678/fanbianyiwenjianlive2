package com.one.cucumber.adapter;

import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.annotation.AbstractC0209ag;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.ImageView;
import android.widget.TextView;
import com.one.cucumber.entity.GridItem;
import java.util.ArrayList;

/* renamed from: com.one.cucumber.adapter.c */
/* loaded from: classes4.dex */
public class C8772c extends ArrayAdapter implements AdapterView.OnItemClickListener {

    /* renamed from: a */
    private ArrayList<GridItem> f28521a;

    /* renamed from: b */
    private int f28522b;

    @Override // android.widget.AdapterView.OnItemClickListener
    public void onItemClick(AdapterView<?> adapterView, View view, int i, long j) {
    }

    /* renamed from: a */
    public ArrayList<GridItem> m41641a() {
        return this.f28521a;
    }

    /* renamed from: a */
    public void m41640a(ArrayList<GridItem> arrayList) {
        this.f28521a = arrayList;
    }

    public C8772c(@AbstractC0208af Context context, int i, ArrayList<GridItem> arrayList) {
        super(context, i);
        this.f28521a = arrayList;
    }

    @Override // android.widget.ArrayAdapter, android.widget.Adapter
    @AbstractC0208af
    public View getView(int i, @AbstractC0209ag View view, @AbstractC0208af ViewGroup viewGroup) {
        return super.getView(i, view, viewGroup);
    }

    /* renamed from: com.one.cucumber.adapter.c$a */
    /* loaded from: classes4.dex */
    private class C8773a {

        /* renamed from: a */
        TextView f28523a;

        /* renamed from: b */
        ImageView f28524b;

        private C8773a() {
        }
    }
}
