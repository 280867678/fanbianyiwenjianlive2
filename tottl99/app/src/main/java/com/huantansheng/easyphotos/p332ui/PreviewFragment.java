package com.huantansheng.easyphotos.p332ui;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.huantansheng.easyphotos.p332ui.p333a.C5173d;
import p063c.p219j.p220a.C3090f;
import p063c.p219j.p220a.C3092h;

/* renamed from: com.huantansheng.easyphotos.ui.PreviewFragment */
/* loaded from: classes.dex */
public class PreviewFragment extends Fragment implements C5173d.AbstractC5175b {

    /* renamed from: a */
    private AbstractC5141a f20073a;

    /* renamed from: b */
    private RecyclerView f20074b;

    /* renamed from: c */
    private C5173d f20075c;

    /* renamed from: com.huantansheng.easyphotos.ui.PreviewFragment$a */
    /* loaded from: classes.dex */
    public interface AbstractC5141a {
        /* renamed from: x */
        void mo18701x(int i);
    }

    /* renamed from: I */
    public void mo18707I() {
        this.f20075c.notifyDataSetChanged();
    }

    /* renamed from: J */
    public void mo18708J(int i) {
        this.f20075c.mo18740d(i);
        if (i != -1) {
            this.f20074b.mo3905t1(i);
        }
    }

    @Override // com.huantansheng.easyphotos.p332ui.p333a.C5173d.AbstractC5175b
    /* renamed from: b */
    public void mo18709b(int i) {
        this.f20073a.mo18701x(i);
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        if (context instanceof AbstractC5141a) {
            this.f20073a = (AbstractC5141a) context;
            return;
        }
        throw new RuntimeException(context.toString() + " must implement OnPreviewFragmentClickListener");
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(C3092h.f12954e, viewGroup, false);
        this.f20074b = (RecyclerView) inflate.findViewById(C3090f.f12905c0);
        this.f20075c = new C5173d(getActivity(), this);
        this.f20074b.setLayoutManager(new LinearLayoutManager(getActivity(), 0, false));
        this.f20074b.setAdapter(this.f20075c);
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        this.f20073a = null;
    }
}
