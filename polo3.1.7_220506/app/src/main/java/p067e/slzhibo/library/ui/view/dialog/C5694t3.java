package p067e.slzhibo.library.ui.view.dialog;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.Nullable;
import android.support.p001v4.content.ContextCompat;
import android.support.p004v7.widget.LinearLayoutManager;
import android.support.p004v7.widget.RecyclerView;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowManager;
import android.widget.LinearLayout;
import com.slzhibo.library.R$array;
import com.slzhibo.library.R$color;
import com.slzhibo.library.R$id;
import com.slzhibo.library.R$layout;
import com.slzhibo.library.R$style;
import com.slzhibo.library.model.CountryCodeEntity;
import com.slzhibo.library.model.MenuEntity;
import com.slzhibo.library.utils.adapter.BaseQuickAdapter;
import com.slzhibo.library.utils.adapter.BaseViewHolder;
import com.tencent.smtt.sdk.TbsDownloadConfig;
import java.util.ArrayList;
import java.util.List;

/* compiled from: BottomDialogUtils.java */
/* renamed from: e.t.a.h.f.b.t3 */
/* loaded from: classes2.dex */
public class C5694t3 {

    /* compiled from: BottomDialogUtils.java */
    /* renamed from: e.t.a.h.f.b.t3$a */
    /* loaded from: classes2.dex */
    public static class C5695a implements BaseQuickAdapter.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C5701g f18749a;

        public C5695a(C5701g gVar) {
            this.f18749a = gVar;
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            this.f18749a.m3430a(i);
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* renamed from: e.t.a.h.f.b.t3$b */
    /* loaded from: classes2.dex */
    public static class View$OnClickListenerC5696b implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ Dialog f18750b;

        public View$OnClickListenerC5696b(Dialog dialog) {
            this.f18750b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f18750b.dismiss();
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* renamed from: e.t.a.h.f.b.t3$c */
    /* loaded from: classes2.dex */
    public static class View$OnClickListenerC5697c implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ C5701g f18751b;

        /* renamed from: c */
        public final /* synthetic */ Dialog f18752c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC5704j f18753d;

        public View$OnClickListenerC5697c(C5701g gVar, Dialog dialog, AbstractC5704j jVar) {
            this.f18751b = gVar;
            this.f18752c = dialog;
            this.f18753d = jVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MenuEntity a = this.f18751b.m3431a();
            if (a != null) {
                this.f18752c.dismiss();
                AbstractC5704j jVar = this.f18753d;
                if (jVar != null) {
                    jVar.mo3417a(C5694t3.m3432b(a.position));
                }
            }
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* renamed from: e.t.a.h.f.b.t3$d */
    /* loaded from: classes2.dex */
    public static class C5698d implements BaseQuickAdapter.OnItemClickListener {

        /* renamed from: a */
        public final /* synthetic */ C5702h f18754a;

        public C5698d(C5702h hVar) {
            this.f18754a = hVar;
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
            this.f18754a.m3425a(i);
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* renamed from: e.t.a.h.f.b.t3$e */
    /* loaded from: classes2.dex */
    public static class View$OnClickListenerC5699e implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ Dialog f18755b;

        public View$OnClickListenerC5699e(Dialog dialog) {
            this.f18755b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f18755b.dismiss();
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* renamed from: e.t.a.h.f.b.t3$f */
    /* loaded from: classes2.dex */
    public static class View$OnClickListenerC5700f implements View.OnClickListener {

        /* renamed from: b */
        public final /* synthetic */ C5702h f18756b;

        /* renamed from: c */
        public final /* synthetic */ Dialog f18757c;

        /* renamed from: d */
        public final /* synthetic */ AbstractC5703i f18758d;

        public View$OnClickListenerC5700f(C5702h hVar, Dialog dialog, AbstractC5703i iVar) {
            this.f18756b = hVar;
            this.f18757c = dialog;
            this.f18758d = iVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CountryCodeEntity a = this.f18756b.m3426a();
            if (a != null) {
                this.f18757c.dismiss();
                AbstractC5703i iVar = this.f18758d;
                if (iVar != null) {
                    iVar.mo3418a(a, this.f18756b.m3420b());
                }
            }
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* renamed from: e.t.a.h.f.b.t3$g */
    /* loaded from: classes2.dex */
    public static class C5701g extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {

        /* renamed from: a */
        public int f18759a;

        public /* synthetic */ C5701g(int i, List list, BottomDialogUtils s3Var) {
            this(i, list);
        }

        public C5701g(int i, @Nullable List<MenuEntity> list) {
            super(i, list);
            this.f18759a = -1;
        }

        /* renamed from: a */
        public final void m3430a(int i) {
            this.f18759a = i;
            notifyDataSetChanged();
        }

        /* renamed from: a */
        public final MenuEntity m3431a() {
            return getItem(this.f18759a);
        }

        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            boolean z = this.f18759a == baseViewHolder.getAdapterPosition();
            baseViewHolder.setText(R$id.tv_item_title, menuEntity.menuTitle).setBackgroundColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_list_item_bg_pressed : R$color.fq_list_item_bg_normal)).setTextColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_colorPrimary : R$color.fq_text_black));
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* renamed from: e.t.a.h.f.b.t3$h */
    /* loaded from: classes2.dex */
    public static class C5702h extends BaseQuickAdapter<CountryCodeEntity, BaseViewHolder> {

        /* renamed from: a */
        public int f18760a;

        public /* synthetic */ C5702h(int i, List list, BottomDialogUtils s3Var) {
            this(i, list);
        }

        public C5702h(int i, @Nullable List<CountryCodeEntity> list) {
            super(i, list);
            this.f18760a = -1;
        }

        /* renamed from: b */
        public final int m3420b() {
            return this.f18760a;
        }

        /* renamed from: a */
        public final void m3425a(int i) {
            this.f18760a = i;
            notifyDataSetChanged();
        }

        /* renamed from: a */
        public final CountryCodeEntity m3426a() {
            return getItem(this.f18760a);
        }

        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, CountryCodeEntity countryCodeEntity) {
            boolean z = this.f18760a == baseViewHolder.getAdapterPosition();
            baseViewHolder.setText(R$id.tv_item_title, m3424a(countryCodeEntity)).setBackgroundColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_list_item_bg_pressed : R$color.fq_list_item_bg_normal)).setTextColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_colorPrimary : R$color.fq_text_black));
        }

        /* renamed from: a */
        public final String m3424a(CountryCodeEntity countryCodeEntity) {
            return countryCodeEntity.countryName + "(+" + countryCodeEntity.countryCode + ")";
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* renamed from: e.t.a.h.f.b.t3$i */
    /* loaded from: classes2.dex */
    public interface AbstractC5703i {
        /* renamed from: a */
        void mo3418a(CountryCodeEntity countryCodeEntity, int i);
    }

    /* compiled from: BottomDialogUtils.java */
    /* renamed from: e.t.a.h.f.b.t3$j */
    /* loaded from: classes2.dex */
    public interface AbstractC5704j {
        /* renamed from: a */
        void mo3417a(long j);
    }

    /* renamed from: b */
    public static long m3432b(int i) {
        switch (i) {
            case 0:
                return 900L;
            case 1:
                return 1800L;
            case 2:
                return 3600L;
            case 3:
                return 28800L;
            case 4:
                return TbsDownloadConfig.DEFAULT_RETRY_INTERVAL_SEC;
            case 5:
                return 259200L;
            case 6:
                return 604800L;
            case 7:
                return 2592000L;
            default:
                return -1L;
        }
    }

    /* renamed from: a */
    public static void m3434a(Context context, AbstractC5704j jVar) {
        Dialog dialog = new Dialog(context, R$style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R$layout.fq_dialog_live_banned, (ViewGroup) new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R$id.rv_operate);
        C5701g gVar = new C5701g(R$layout.fq_item_list_banned_view, m3435a(context), null);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        gVar.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(gVar);
        gVar.setOnItemClickListener(new C5695a(gVar));
        inflate.findViewById(R$id.tv_cancel).setOnClickListener(new View$OnClickListenerC5696b(dialog));
        inflate.findViewById(R$id.tv_submit).setOnClickListener(new View$OnClickListenerC5697c(gVar, dialog, jVar));
        Window window = dialog.getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.height = -2;
                attributes.width = -1;
                attributes.dimAmount = 0.5f;
                attributes.gravity = 80;
                window.setAttributes(attributes);
            }
        }
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(inflate);
        dialog.show();
    }

    /* renamed from: a */
    public static Dialog m3433a(Context context, List<CountryCodeEntity> list, AbstractC5703i iVar) {
        Dialog dialog = new Dialog(context, R$style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R$layout.fq_dialog_country_code, (ViewGroup) new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R$id.rv_operate);
        C5702h hVar = new C5702h(R$layout.fq_item_list_banned_view, list, null);
        inflate.findViewById(R$id.tv_dialog_title).setVisibility(4);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        hVar.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(hVar);
        hVar.setOnItemClickListener(new C5698d(hVar));
        inflate.findViewById(R$id.tv_cancel).setOnClickListener(new View$OnClickListenerC5699e(dialog));
        inflate.findViewById(R$id.tv_submit).setOnClickListener(new View$OnClickListenerC5700f(hVar, dialog, iVar));
        Window window = dialog.getWindow();
        if (window != null) {
            window.getDecorView().setPadding(0, 0, 0, 0);
            WindowManager.LayoutParams attributes = window.getAttributes();
            if (attributes != null) {
                attributes.height = -2;
                attributes.width = -1;
                attributes.dimAmount = 0.5f;
                attributes.gravity = 80;
                window.setAttributes(attributes);
            }
        }
        dialog.setCanceledOnTouchOutside(true);
        dialog.setContentView(inflate);
        dialog.show();
        return dialog;
    }

    /* renamed from: a */
    public static List<MenuEntity> m3435a(Context context) {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(R$array.banned_text);
        for (int i = 0; i < stringArray.length; i++) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[i];
            menuEntity.position = i;
            arrayList.add(menuEntity);
        }
        return arrayList;
    }
}
