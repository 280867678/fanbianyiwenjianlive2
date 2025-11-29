package p067e.p103c.p104a.p108f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.p004v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.View;
import android.view.Window;
import android.widget.ImageView;
import android.widget.TextView;
import com.alibaba.fastjson.JSON;
import com.blmvl.blvl.adapter.ComplaintOptionsAdapter;
import com.blmvl.blvl.bean.ComplaintOptionsBean;
import com.blmvl.blvl.bean.VideoBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.SpacesItemDecoration;
import java.util.ArrayList;
import java.util.List;
import p067e.p103c.p104a.p111i.HttpCallback;
import p067e.p103c.p104a.p111i.HttpUtil;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p132a.AbsDialog;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.RecyclerViewUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.f.a0 */
/* loaded from: classes.dex */
public class ComplaintOptionsDialog extends AbsDialog implements View.OnClickListener, BaseListViewAdapter.AbstractC0888a<ComplaintOptionsBean> {

    /* renamed from: b */
    public ImageView f12721b;

    /* renamed from: c */
    public RecyclerView f12722c;

    /* renamed from: d */
    public TextView f12723d;

    /* renamed from: e */
    public ComplaintOptionsAdapter f12724e;

    /* renamed from: f */
    public VideoBean f12725f;

    /* renamed from: g */
    public ComplaintOptionsBean f12726g;

    /* compiled from: ComplaintOptionsDialog.java */
    /* renamed from: e.c.a.f.a0$a */
    /* loaded from: classes.dex */
    public class C4118a extends HttpCallback {
        public C4118a() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            ComplaintOptionsDialog.this.dismiss();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            ComplaintOptionsDialog.this.dismiss();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onNetworkError() {
            super.onNetworkError();
            ComplaintOptionsDialog.this.dismiss();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
                    List parseArray = JSON.parseArray(str, String.class);
                    if (parseArray == null || parseArray.isEmpty()) {
                        ComplaintOptionsDialog.this.dismiss();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i = 0; i < parseArray.size(); i++) {
                        ComplaintOptionsBean complaintOptionsBean = new ComplaintOptionsBean();
                        complaintOptionsBean.setName((String) parseArray.get(i));
                        arrayList.add(complaintOptionsBean);
                    }
                    ComplaintOptionsDialog.this.f12724e.refreshAddItems(arrayList);
                    return;
                }
                ComplaintOptionsDialog.this.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
                ComplaintOptionsDialog.this.dismiss();
            }
        }
    }

    /* compiled from: ComplaintOptionsDialog.java */
    /* renamed from: e.c.a.f.a0$b */
    /* loaded from: classes.dex */
    public class C4119b extends HttpCallback {
        public C4119b() {
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onError() {
            super.onError();
            ToastUtil.m9102c(ComplaintOptionsDialog.this.getContext(), CustomWordUtil.m9463a((int) R.string.str_submit_fail));
            ComplaintOptionsDialog.this.dismiss();
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onException(int i, String str) {
            super.onException(i, str);
            try {
                if (!TextUtils.isEmpty(str)) {
                    ToastUtil.m9102c(ComplaintOptionsDialog.this.getContext(), str);
                } else {
                    ToastUtil.m9102c(ComplaintOptionsDialog.this.getContext(), CustomWordUtil.m9463a((int) R.string.str_submit_fail));
                }
                ComplaintOptionsDialog.this.dismiss();
            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        @Override // p067e.p103c.p104a.p111i.HttpCallback
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            ToastUtil.m9102c(ComplaintOptionsDialog.this.getContext(), CustomWordUtil.m9463a((int) R.string.str_submit_success));
            ComplaintOptionsDialog.this.dismiss();
        }
    }

    public ComplaintOptionsDialog(@NonNull Context context, VideoBean videoBean) {
        this(context, (int) R.style.SlideDialog);
        this.f12725f = videoBean;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: b */
    public void mo9243b(Window window) {
        this.f12721b = (ImageView) window.findViewById(R.id.img_close);
        this.f12721b.setOnClickListener(this);
        this.f12722c = (RecyclerView) window.findViewById(R.id.recyclerView);
        this.f12723d = (TextView) window.findViewById(R.id.btn_submit);
        this.f12723d.setOnClickListener(this);
        this.f12722c.setLayoutManager(RecyclerViewUtil.m9212a(getContext()));
        this.f12722c.addItemDecoration(new SpacesItemDecoration(DpUtil.m9101a(getContext(), 15), DpUtil.m9101a(getContext(), 20)));
        this.f12724e = new ComplaintOptionsAdapter();
        this.f12724e.setOnItemClickListener(this);
        this.f12722c.setAdapter(this.f12724e);
        m9942h();
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: c */
    public int mo9242c() {
        return 80;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: d */
    public int mo9241d() {
        return R.layout.dialog_complaint_options;
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: e */
    public int mo9240e() {
        return DpUtil.m9101a(getContext(), 350);
    }

    @Override // p067e.p130f.p131a.p132a.AbsDialog
    /* renamed from: f */
    public int mo9239f() {
        return -1;
    }

    /* renamed from: h */
    public final void m9942h() {
        HttpUtil.m9688f(new C4118a());
    }

    /* renamed from: i */
    public final void m9941i() {
        ComplaintOptionsBean complaintOptionsBean = this.f12726g;
        if (complaintOptionsBean == null || TextUtils.isEmpty(complaintOptionsBean.getName()) || this.f12725f == null) {
            ToastUtil.m9102c(getContext(), getContext().getString(R.string.str_select_reason_complaint));
        } else {
            HttpUtil.m9718c(this.f12726g.getName(), this.f12725f.getId(), new C4119b());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close) {
            dismiss();
        } else if (view.getId() == R.id.btn_submit) {
            m9941i();
        }
    }

    public ComplaintOptionsDialog(@NonNull Context context, int i) {
        super(context, i);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9802a(View view, ComplaintOptionsBean complaintOptionsBean, int i) {
        try {
            int itemCount = this.f12724e.getItemCount();
            List items = this.f12724e.getItems();
            int i2 = 0;
            while (i2 < itemCount) {
                ((ComplaintOptionsBean) items.get(i2)).setChecked(i2 == i);
                i2++;
            }
            this.f12726g = complaintOptionsBean;
            this.f12724e.notifyDataSetChanged();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
