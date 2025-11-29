package com.huantansheng.easyphotos.p331ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p331ui.p332a.C5198d;
import p063c.p219j.p220a.C3108f;
import p063c.p219j.p220a.C3110h;

/* renamed from: com.huantansheng.easyphotos.ui.PreviewFragment */
/* loaded from: classes.dex */
public class PreviewFragment extends Fragment implements C5198d.AbstractC5200b {

    /* renamed from: a */
    private AbstractC5166a f20086a;

    /* renamed from: b */
    private RecyclerView f20087b;

    /* renamed from: c */
    private C5198d f20088c;

    /* renamed from: com.huantansheng.easyphotos.ui.PreviewFragment$a */
    /* loaded from: classes.dex */
    public interface AbstractC5166a {
        /* renamed from: x */
        void mo8017x(int i);
    }

    /* renamed from: I */
    public void m8019I() {
        this.f20088c.notifyDataSetChanged();
    }

    /* renamed from: J */
    public void m8018J(int i) {
        this.f20088c.m7936d(i);
        if (i != -1) {
            this.f20087b.m23695t1(i);
        }
    }

    @Override // com.huantansheng.easyphotos.p331ui.p332a.C5198d.AbstractC5200b
    /* renamed from: b */
    public void mo7935b(int i) {
        this.f20086a.mo8017x(i);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof AbstractC5166a) {
            this.f20086a = (AbstractC5166a) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnPreviewFragmentClickListener");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C3110h.f12960e, viewGroup, false);
        this.f20087b = (RecyclerView) inflate.findViewById(C3108f.f12911c0);
        this.f20088c = new C5198d(getActivity(), this);
        this.f20087b.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        this.f20087b.setAdapter(this.f20088c);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f20086a = null;
    }
}
