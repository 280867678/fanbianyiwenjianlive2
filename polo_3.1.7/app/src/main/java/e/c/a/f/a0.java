package e.c.a.f;

import android.content.Context;
import android.support.annotation.NonNull;
import android.support.v7.widget.RecyclerView;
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
import e.c.a.i.d;
import e.c.a.k.n;
import e.f.a.d.d0;
import e.f.a.d.m0;
import java.util.ArrayList;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: ComplaintOptionsDialog.java */
/* loaded from: classes.dex */
public class a0 extends e.f.a.a.a implements View.OnClickListener, BaseListViewAdapter.a<ComplaintOptionsBean> {

    /* renamed from: b  reason: collision with root package name */
    public ImageView f8313b;

    /* renamed from: c  reason: collision with root package name */
    public RecyclerView f8314c;

    /* renamed from: d  reason: collision with root package name */
    public TextView f8315d;

    /* renamed from: e  reason: collision with root package name */
    public ComplaintOptionsAdapter f8316e;

    /* renamed from: f  reason: collision with root package name */
    public VideoBean f8317f;

    /* renamed from: g  reason: collision with root package name */
    public ComplaintOptionsBean f8318g;

    /* compiled from: ComplaintOptionsDialog.java */
    /* loaded from: classes.dex */
    public class a extends e.c.a.i.a {
        public a() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            a0.this.dismiss();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            a0.this.dismiss();
        }

        @Override // e.c.a.i.a
        public void onNetworkError() {
            super.onNetworkError();
            a0.this.dismiss();
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            try {
                if (!TextUtils.isEmpty(str)) {
                    List parseArray = JSON.parseArray(str, String.class);
                    if (parseArray == null || parseArray.isEmpty()) {
                        a0.this.dismiss();
                        return;
                    }
                    ArrayList arrayList = new ArrayList();
                    for (int i2 = 0; i2 < parseArray.size(); i2++) {
                        ComplaintOptionsBean complaintOptionsBean = new ComplaintOptionsBean();
                        complaintOptionsBean.setName((String) parseArray.get(i2));
                        arrayList.add(complaintOptionsBean);
                    }
                    a0.this.f8316e.refreshAddItems(arrayList);
                    return;
                }
                a0.this.dismiss();
            } catch (Exception e2) {
                e2.printStackTrace();
                a0.this.dismiss();
            }
        }
    }

    /* compiled from: ComplaintOptionsDialog.java */
    /* loaded from: classes.dex */
    public class b extends e.c.a.i.a {
        public b() {
        }

        @Override // e.c.a.i.a
        public void onError() {
            super.onError();
            m0.c(a0.this.getContext(), n.a((int) R.string.str_submit_fail));
            a0.this.dismiss();
        }

        @Override // e.c.a.i.a
        public void onException(int i2, String str) {
            super.onException(i2, str);
            try {
                if (!TextUtils.isEmpty(str)) {
                    m0.c(a0.this.getContext(), str);
                } else {
                    m0.c(a0.this.getContext(), n.a((int) R.string.str_submit_fail));
                }
                a0.this.dismiss();
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }

        @Override // e.c.a.i.a
        public void onSuccess(String str, String str2, boolean z, boolean z2) {
            super.onSuccess(str, str2, z, z2);
            m0.c(a0.this.getContext(), n.a((int) R.string.str_submit_success));
            a0.this.dismiss();
        }
    }

    public a0(@NonNull Context context, VideoBean videoBean) {
        this(context, (int) R.style.SlideDialog);
        this.f8317f = videoBean;
    }

    @Override // e.f.a.a.a
    public void b(Window window) {
        this.f8313b = (ImageView) window.findViewById(R.id.img_close);
        this.f8313b.setOnClickListener(this);
        this.f8314c = (RecyclerView) window.findViewById(R.id.recyclerView);
        this.f8315d = (TextView) window.findViewById(R.id.btn_submit);
        this.f8315d.setOnClickListener(this);
        this.f8314c.setLayoutManager(d0.a(getContext()));
        this.f8314c.addItemDecoration(new SpacesItemDecoration(e.f.a.d.n.a(getContext(), 15), e.f.a.d.n.a(getContext(), 20)));
        this.f8316e = new ComplaintOptionsAdapter();
        this.f8316e.setOnItemClickListener(this);
        this.f8314c.setAdapter(this.f8316e);
        h();
    }

    @Override // e.f.a.a.a
    public int c() {
        return 80;
    }

    @Override // e.f.a.a.a
    public int d() {
        return R.layout.dialog_complaint_options;
    }

    @Override // e.f.a.a.a
    public int e() {
        return e.f.a.d.n.a(getContext(), 350);
    }

    @Override // e.f.a.a.a
    public int f() {
        return -1;
    }

    public final void h() {
        d.f(new a());
    }

    public final void i() {
        ComplaintOptionsBean complaintOptionsBean = this.f8318g;
        if (complaintOptionsBean == null || TextUtils.isEmpty(complaintOptionsBean.getName()) || this.f8317f == null) {
            m0.c(getContext(), getContext().getString(R.string.str_select_reason_complaint));
        } else {
            d.c(this.f8318g.getName(), this.f8317f.getId(), new b());
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        if (view.getId() == R.id.img_close) {
            dismiss();
        } else if (view.getId() == R.id.btn_submit) {
            i();
        }
    }

    public a0(@NonNull Context context, int i2) {
        super(context, i2);
    }

    public void a(View view, ComplaintOptionsBean complaintOptionsBean, int i2) {
        try {
            int itemCount = this.f8316e.getItemCount();
            List items = this.f8316e.getItems();
            int i3 = 0;
            while (i3 < itemCount) {
                ((ComplaintOptionsBean) items.get(i3)).setChecked(i3 == i2);
                i3++;
            }
            this.f8318g = complaintOptionsBean;
            this.f8316e.notifyDataSetChanged();
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }
}
