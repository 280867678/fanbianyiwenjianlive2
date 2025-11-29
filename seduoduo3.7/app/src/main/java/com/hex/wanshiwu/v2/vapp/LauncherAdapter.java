package com.hex.wanshiwu.v2.vapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.aiyouni.sdd67.R;
import com.fanchen.imovie.view.TriangleLabelView;
import com.hex.wanshiwu.v2.util.ImageLoaderHelper;
import com.hex.wanshiwu.v2.util.ImgPathUtils;
import com.hex.wanshiwu.widgets.LauncherIconView;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.hex.wanshiwu.v2.vapp.LauncherAdapter */
/* loaded from: classes2.dex */
public class LauncherAdapter extends RecyclerView.Adapter<ViewHolder> {

    /* renamed from: c */
    public List<VAppData> f32304c = new ArrayList();

    /* renamed from: d */
    public ViewHolder.OnClickListener f32305d;

    /* renamed from: e */
    public ImageLoaderHelper f32306e;

    /* renamed from: com.hex.wanshiwu.v2.vapp.LauncherAdapter$ViewHolder */
    /* loaded from: classes2.dex */
    public static class ViewHolder extends RecyclerView.ViewHolder {

        /* renamed from: a */
        public LauncherIconView f32307a;

        /* renamed from: b */
        public TextView f32308b;

        /* renamed from: c */
        public VAppData f32309c;

        /* renamed from: d */
        public TriangleLabelView f32310d;

        /* renamed from: e */
        public boolean f32311e = false;

        /* renamed from: com.hex.wanshiwu.v2.vapp.LauncherAdapter$ViewHolder$OnClickListener */
        /* loaded from: classes2.dex */
        public interface OnClickListener {
            /* renamed from: a */
            void mo8882a(VAppData vAppData);

            /* renamed from: b */
            void mo8881b(VAppData vAppData);
        }

        public ViewHolder(@NonNull View view, final OnClickListener onClickListener) {
            super(view);
            this.f32307a = (LauncherIconView) view.findViewById(R.id.item_app_icon);
            this.f32308b = (TextView) view.findViewById(R.id.item_app_name);
            this.f32310d = (TriangleLabelView) view.findViewById(R.id.item_app_tips);
            view.setOnClickListener(new View.OnClickListener() { // from class: c.c.a.g.g.b
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    LauncherAdapter.ViewHolder.this.m8884a(onClickListener, view2);
                }
            });
            view.setOnLongClickListener(new View.OnLongClickListener() { // from class: c.c.a.g.g.a
                @Override // android.view.View.OnLongClickListener
                public final boolean onLongClick(View view2) {
                    return LauncherAdapter.ViewHolder.this.m8883b(onClickListener, view2);
                }
            });
        }

        /* renamed from: a */
        public /* synthetic */ void m8884a(OnClickListener onClickListener, View view) {
            onClickListener.mo8881b(this.f32309c);
        }

        /* renamed from: b */
        public /* synthetic */ boolean m8883b(OnClickListener onClickListener, View view) {
            onClickListener.mo8882a(this.f32309c);
            return true;
        }

        /* renamed from: a */
        public void m8885a(ImageLoaderHelper imageLoaderHelper, VAppData vAppData) {
            if (vAppData.isNeedUpdate) {
                this.f32310d.setSecondaryText("更新");
                this.f32310d.setVisibility(0);
            } else if (vAppData.isFree) {
                this.f32310d.setSecondaryText("免费");
                this.f32310d.setVisibility(0);
            } else if (vAppData.isHot) {
                this.f32310d.setSecondaryText("热门");
                this.f32310d.setVisibility(0);
            } else {
                this.f32310d.setVisibility(4);
            }
            if (!vAppData.shareUrl.isEmpty()) {
                this.f32310d.setSecondaryText("可分享");
                this.f32310d.setVisibility(0);
            }
            this.f32309c = vAppData;
            imageLoaderHelper.mo8925a(this.f32307a, ImgPathUtils.m8924a(vAppData.iconUrl));
            this.f32308b.setText(vAppData.appTitle);
            this.f32311e = false;
            this.f32307a.m8785a(vAppData.getVAppInstallProgress(), this.f32311e);
        }
    }

    public LauncherAdapter(ImageLoaderHelper imageLoaderHelper, ViewHolder.OnClickListener onClickListener) {
        this.f32305d = onClickListener;
        this.f32306e = imageLoaderHelper;
    }

    /* renamed from: a */
    public void mo8886b(@NonNull ViewHolder viewHolder, int i) {
        viewHolder.m8885a(this.f32306e, this.f32304c.get(i));
    }

    /* renamed from: a */
    public void m8889a(List<VAppData> list) {
        this.f32304c.clear();
        this.f32304c.addAll(list);
        m37425e();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    @NonNull
    /* renamed from: b  reason: avoid collision after fix types in other method */
    public ViewHolder mo8887b(@NonNull ViewGroup viewGroup, int i) {
        return new ViewHolder(LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.item_launcher_app_v2, viewGroup, false), this.f32305d);
    }

    /* renamed from: a */
    public void m8890a(VAppData vAppData) {
        int indexOf = this.f32304c.indexOf(vAppData);
        if (indexOf != -1) {
            m37430c(indexOf);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: b */
    public int mo8888b() {
        return this.f32304c.size();
    }
}
