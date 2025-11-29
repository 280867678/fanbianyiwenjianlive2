package com.one.cucumber.adapter;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.support.annotation.AbstractC0208af;
import android.support.p022v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import cc.shinichi.library.ImagePreview;
import cc.shinichi.library.bean.ImageInfo;
import cc.shinichi.library.view.p036a.AbstractC1058c;
import cc.shinichi.library.view.p036a.AbstractC1059d;
import com.one.cucumber.C8607R;
import com.one.cucumber.entity.MyVideoBean;
import com.one.cucumber.p280d.C8930b;
import com.one.cucumber.p292ui.video.CommunityDetailActivity;
import com.one.cucumber.utils.C10680c;
import com.one.cucumber.utils.C10700h;
import com.one.cucumber.utils.C10723w;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class CommunityGraphicAdapter extends RecyclerView.Adapter<C8646a> implements View.OnClickListener {

    /* renamed from: a */
    private ArrayList<String> f27865a = new ArrayList<>();

    /* renamed from: b */
    private ArrayList<String> f27866b = new ArrayList<>();

    /* renamed from: c */
    private Context f27867c;

    /* renamed from: d */
    private int f27868d;

    /* renamed from: e */
    private boolean f27869e;

    /* renamed from: f */
    private MyVideoBean f27870f;

    /* renamed from: g */
    private AbstractC8647b f27871g;

    /* renamed from: com.one.cucumber.adapter.CommunityGraphicAdapter$b */
    /* loaded from: classes4.dex */
    public interface AbstractC8647b {
        /* renamed from: a */
        void m41976a(String str, int i);
    }

    /* renamed from: a */
    public boolean m41992a() {
        return this.f27869e;
    }

    /* renamed from: b */
    public MyVideoBean m41983b() {
        return this.f27870f;
    }

    /* renamed from: a */
    public void m41986a(MyVideoBean myVideoBean) {
        this.f27870f = myVideoBean;
    }

    /* renamed from: a */
    public void m41984a(boolean z) {
        this.f27869e = z;
    }

    public CommunityGraphicAdapter(Context context) {
        this.f27867c = context;
    }

    /* renamed from: a */
    public void m41985a(ArrayList<String> arrayList) {
        this.f27865a = arrayList;
        notifyDataSetChanged();
    }

    /* renamed from: b */
    public void m41981b(ArrayList<String> arrayList) {
        this.f27866b.addAll(arrayList);
    }

    @AbstractC0208af
    /* renamed from: a */
    public C8646a onCreateViewHolder(@AbstractC0208af ViewGroup viewGroup, int i) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(C8607R.C8611layout.item_graphic, viewGroup, false);
        inflate.setOnClickListener(this);
        return new C8646a(inflate);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.CommunityGraphicAdapter$1 */
    /* loaded from: classes4.dex */
    public class View$OnClickListenerC86431 implements View.OnClickListener {

        /* renamed from: a */
        final /* synthetic */ int f27872a;

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public static /* synthetic */ boolean m41978a(Activity activity, View view, int i) {
            return false;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public static /* synthetic */ void m41977b(Activity activity, View view, int i) {
        }

        View$OnClickListenerC86431(int i) {
            this.f27872a = i;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (CommunityGraphicAdapter.this.f27870f != null && CommunityGraphicAdapter.this.f27870f.getResourceType() == 7) {
                CommunityDetailActivity.m37706a(CommunityGraphicAdapter.this.f27867c, CommunityGraphicAdapter.this.f27870f.getId() == 0 ? CommunityGraphicAdapter.this.f27870f.getMovId() : CommunityGraphicAdapter.this.f27870f.getId(), CommunityGraphicAdapter.this.f27870f.getResourceType(), CommunityGraphicAdapter.this.f27870f.getJCoverItem());
            } else if (CommunityGraphicAdapter.this.f27866b.size() > 0) {
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < CommunityGraphicAdapter.this.f27866b.size(); i++) {
                    ImageInfo imageInfo = new ImageInfo();
                    imageInfo.setThumbnailUrl(C10680c.m36272p(C10700h.m36195a().m36183c((String) CommunityGraphicAdapter.this.f27865a.get(i)) + ((String) CommunityGraphicAdapter.this.f27865a.get(i))));
                    imageInfo.setOriginUrl(C10680c.m36272p(C10700h.m36195a().m36183c((String) CommunityGraphicAdapter.this.f27866b.get(i)) + ((String) CommunityGraphicAdapter.this.f27866b.get(i))));
                    arrayList.add(imageInfo);
                }
                ImagePreview.m70337a().m70333a(CommunityGraphicAdapter.this.f27867c).m70336a(this.f27872a).m70326a(arrayList).m70332a(ImagePreview.LoadStrategy.Default).m70322b(C10723w.f36409h).m70315d(300).m70305g(false).m70308f(true).m70314d(true).m70311e(true).m70320b(true).m70309f(C8607R.C8609drawable.ic_action_close).m70325a(false).m70306g(C8607R.C8609drawable.icon_download_new).m70302h(true).m70312e(C8607R.C8609drawable.shape_indicator_bg).m70303h(C8607R.C8609drawable.load_failed).m70331a($$Lambda$CommunityGraphicAdapter$1$h93m7Bg2ffVqIp5z3dWbXINlDaw.INSTANCE).m70330a($$Lambda$CommunityGraphicAdapter$1$u9y5W2wG1jI2w6_wKMzn6x4CPeE.INSTANCE).m70329a(new AbstractC1058c() { // from class: com.one.cucumber.adapter.CommunityGraphicAdapter.1.2
                    @Override // cc.shinichi.library.view.p036a.AbstractC1058c
                    /* renamed from: a */
                    public void mo38014a(int i2) {
                    }

                    @Override // cc.shinichi.library.view.p036a.AbstractC1058c
                    /* renamed from: a */
                    public void mo38013a(int i2, float f, int i3) {
                    }

                    @Override // cc.shinichi.library.view.p036a.AbstractC1058c
                    /* renamed from: b */
                    public void mo38012b(int i2) {
                    }
                }).m70334a(ImagePreview.f3002a, new AbstractC1059d() { // from class: com.one.cucumber.adapter.CommunityGraphicAdapter.1.1
                    @Override // cc.shinichi.library.view.p036a.AbstractC1059d
                    /* renamed from: a */
                    public void mo38016a(View view2) {
                    }

                    @Override // cc.shinichi.library.view.p036a.AbstractC1059d
                    /* renamed from: a */
                    public void mo38015a(View view2, int i2) {
                        ((ProgressBar) view2.findViewById(C8607R.C8610id.sh_progress_view)).setProgress(i2);
                        ((TextView) view2.findViewById(C8607R.C8610id.sh_progress_text)).setText(i2 + "%");
                    }
                }).m70338A();
            }
        }
    }

    /* renamed from: a */
    public void onBindViewHolder(@AbstractC0208af C8646a aVar, @SuppressLint({"RecyclerView"}) int i) {
        aVar.itemView.setTag(Integer.valueOf(i));
        aVar.f27876a.setOnClickListener(new View$OnClickListenerC86431(i));
        aVar.f27877b.setVisibility(this.f27869e ? 0 : 8);
        if (this.f27865a.size() == 1) {
            aVar.f27876a.setLayoutParams(new RelativeLayout.LayoutParams(-1, -2));
            if (!this.f27865a.get(0).toLowerCase().equals("default.png")) {
                C8930b.m41333c(aVar.f27876a, this.f27865a.get(i));
                return;
            }
            return;
        }
        aVar.f27876a.setLayoutParams(new RelativeLayout.LayoutParams(-1, this.f27868d));
        C8930b.m41333c(aVar.f27876a, this.f27865a.get(i));
    }

    /* renamed from: a */
    public void m41991a(int i) {
        this.f27868d = i;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        return this.f27865a.size();
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        AbstractC8647b bVar = this.f27871g;
        if (bVar != null) {
            bVar.m41976a(this.f27865a.get(((Integer) view.getTag()).intValue()), ((Integer) view.getTag()).intValue());
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.one.cucumber.adapter.CommunityGraphicAdapter$a */
    /* loaded from: classes4.dex */
    public class C8646a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        ImageView f27876a;

        /* renamed from: b */
        ImageView f27877b;

        public C8646a(View view) {
            super(view);
            this.f27876a = (ImageView) view.findViewById(C8607R.C8610id.img_item_graphic);
            this.f27877b = (ImageView) view.findViewById(C8607R.C8610id.img_item_start);
        }
    }

    /* renamed from: a */
    public void m41988a(AbstractC8647b bVar) {
        this.f27871g = bVar;
    }
}
