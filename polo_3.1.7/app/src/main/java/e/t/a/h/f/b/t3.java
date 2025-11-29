package e.t.a.h.f.b;

import android.app.Dialog;
import android.content.Context;
import android.support.annotation.Nullable;
import android.support.v4.content.ContextCompat;
import android.support.v7.widget.LinearLayoutManager;
import android.support.v7.widget.RecyclerView;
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
/* loaded from: classes2.dex */
public class t3 {

    /* compiled from: BottomDialogUtils.java */
    /* loaded from: classes2.dex */
    public static class a implements BaseQuickAdapter.OnItemClickListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ g f12931a;

        public a(g gVar) {
            this.f12931a = gVar;
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            this.f12931a.a(i2);
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* loaded from: classes2.dex */
    public static class b implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Dialog f12932b;

        public b(Dialog dialog) {
            this.f12932b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f12932b.dismiss();
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* loaded from: classes2.dex */
    public static class c implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ g f12933b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Dialog f12934c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ j f12935d;

        public c(g gVar, Dialog dialog, j jVar) {
            this.f12933b = gVar;
            this.f12934c = dialog;
            this.f12935d = jVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            MenuEntity a2 = this.f12933b.a();
            if (a2 != null) {
                this.f12934c.dismiss();
                j jVar = this.f12935d;
                if (jVar != null) {
                    jVar.a(t3.b(a2.position));
                }
            }
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* loaded from: classes2.dex */
    public static class d implements BaseQuickAdapter.OnItemClickListener {

        /* renamed from: a  reason: collision with root package name */
        public final /* synthetic */ h f12936a;

        public d(h hVar) {
            this.f12936a = hVar;
        }

        @Override // com.slzhibo.library.utils.adapter.BaseQuickAdapter.OnItemClickListener
        public void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
            this.f12936a.a(i2);
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* loaded from: classes2.dex */
    public static class e implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ Dialog f12937b;

        public e(Dialog dialog) {
            this.f12937b = dialog;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            this.f12937b.dismiss();
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* loaded from: classes2.dex */
    public static class f implements View.OnClickListener {

        /* renamed from: b  reason: collision with root package name */
        public final /* synthetic */ h f12938b;

        /* renamed from: c  reason: collision with root package name */
        public final /* synthetic */ Dialog f12939c;

        /* renamed from: d  reason: collision with root package name */
        public final /* synthetic */ i f12940d;

        public f(h hVar, Dialog dialog, i iVar) {
            this.f12938b = hVar;
            this.f12939c = dialog;
            this.f12940d = iVar;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            CountryCodeEntity a2 = this.f12938b.a();
            if (a2 != null) {
                this.f12939c.dismiss();
                i iVar = this.f12940d;
                if (iVar != null) {
                    iVar.a(a2, this.f12938b.b());
                }
            }
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* loaded from: classes2.dex */
    public static class g extends BaseQuickAdapter<MenuEntity, BaseViewHolder> {

        /* renamed from: a  reason: collision with root package name */
        public int f12941a;

        public /* synthetic */ g(int i2, List list, s3 s3Var) {
            this(i2, list);
        }

        public g(int i2, @Nullable List<MenuEntity> list) {
            super(i2, list);
            this.f12941a = -1;
        }

        public final void a(int i2) {
            this.f12941a = i2;
            notifyDataSetChanged();
        }

        public final MenuEntity a() {
            return getItem(this.f12941a);
        }

        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, MenuEntity menuEntity) {
            boolean z = this.f12941a == baseViewHolder.getAdapterPosition();
            baseViewHolder.setText(R$id.tv_item_title, menuEntity.menuTitle).setBackgroundColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_list_item_bg_pressed : R$color.fq_list_item_bg_normal)).setTextColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_colorPrimary : R$color.fq_text_black));
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* loaded from: classes2.dex */
    public static class h extends BaseQuickAdapter<CountryCodeEntity, BaseViewHolder> {

        /* renamed from: a  reason: collision with root package name */
        public int f12942a;

        public /* synthetic */ h(int i2, List list, s3 s3Var) {
            this(i2, list);
        }

        public h(int i2, @Nullable List<CountryCodeEntity> list) {
            super(i2, list);
            this.f12942a = -1;
        }

        public final int b() {
            return this.f12942a;
        }

        public final void a(int i2) {
            this.f12942a = i2;
            notifyDataSetChanged();
        }

        public final CountryCodeEntity a() {
            return getItem(this.f12942a);
        }

        /* renamed from: a */
        public void convert(BaseViewHolder baseViewHolder, CountryCodeEntity countryCodeEntity) {
            boolean z = this.f12942a == baseViewHolder.getAdapterPosition();
            baseViewHolder.setText(R$id.tv_item_title, a(countryCodeEntity)).setBackgroundColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_list_item_bg_pressed : R$color.fq_list_item_bg_normal)).setTextColor(R$id.tv_item_title, ContextCompat.getColor(this.mContext, z ? R$color.fq_colorPrimary : R$color.fq_text_black));
        }

        public final String a(CountryCodeEntity countryCodeEntity) {
            return countryCodeEntity.countryName + "(+" + countryCodeEntity.countryCode + ")";
        }
    }

    /* compiled from: BottomDialogUtils.java */
    /* loaded from: classes2.dex */
    public interface i {
        void a(CountryCodeEntity countryCodeEntity, int i2);
    }

    /* compiled from: BottomDialogUtils.java */
    /* loaded from: classes2.dex */
    public interface j {
        void a(long j);
    }

    public static long b(int i2) {
        switch (i2) {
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

    public static void a(Context context, j jVar) {
        Dialog dialog = new Dialog(context, R$style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R$layout.fq_dialog_live_banned, (ViewGroup) new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R$id.rv_operate);
        g gVar = new g(R$layout.fq_item_list_banned_view, a(context), null);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        gVar.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(gVar);
        gVar.setOnItemClickListener(new a(gVar));
        inflate.findViewById(R$id.tv_cancel).setOnClickListener(new b(dialog));
        inflate.findViewById(R$id.tv_submit).setOnClickListener(new c(gVar, dialog, jVar));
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

    public static Dialog a(Context context, List<CountryCodeEntity> list, i iVar) {
        Dialog dialog = new Dialog(context, R$style.ActionSheet);
        View inflate = LayoutInflater.from(context).inflate(R$layout.fq_dialog_country_code, (ViewGroup) new LinearLayout(context), false);
        RecyclerView recyclerView = (RecyclerView) inflate.findViewById(R$id.rv_operate);
        h hVar = new h(R$layout.fq_item_list_banned_view, list, null);
        inflate.findViewById(R$id.tv_dialog_title).setVisibility(4);
        recyclerView.setLayoutManager(new LinearLayoutManager(context));
        hVar.bindToRecyclerView(recyclerView);
        recyclerView.setAdapter(hVar);
        hVar.setOnItemClickListener(new d(hVar));
        inflate.findViewById(R$id.tv_cancel).setOnClickListener(new e(dialog));
        inflate.findViewById(R$id.tv_submit).setOnClickListener(new f(hVar, dialog, iVar));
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

    public static List<MenuEntity> a(Context context) {
        ArrayList arrayList = new ArrayList();
        String[] stringArray = context.getResources().getStringArray(R$array.banned_text);
        for (int i2 = 0; i2 < stringArray.length; i2++) {
            MenuEntity menuEntity = new MenuEntity();
            menuEntity.menuTitle = stringArray[i2];
            menuEntity.position = i2;
            arrayList.add(menuEntity);
        }
        return arrayList;
    }
}
