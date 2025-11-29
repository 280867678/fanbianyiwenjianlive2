package p067e.p103c.p104a.p107e;

import android.support.p004v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.adapter.UploadRuleAnswerAdapter;
import com.blmvl.blvl.adapter.UploadRuleAnswerOptionAdapter;
import com.blmvl.blvl.bean.UploadRuleAnswerItemBean;
import com.blmvl.blvl.bean.UploadRuleAnswerOptionBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.SpacesItemDecoration;
import java.util.List;
import p067e.p103c.p104a.p113k.CustomWordUtil;
import p067e.p130f.p131a.p133b.VHDelegateImpl;
import p067e.p130f.p131a.p135d.DpUtil;
import p067e.p130f.p131a.p135d.RecyclerViewUtil;
import p067e.p130f.p131a.p135d.ToastUtil;
import us.ceubf.qeqeff.R;

/* renamed from: e.c.a.e.a2 */
/* loaded from: classes.dex */
public class UploadRuleAnswerVHDelegate extends VHDelegateImpl<UploadRuleAnswerItemBean> {

    /* renamed from: g */
    public TextView f12313g;

    /* renamed from: h */
    public TextView f12314h;

    /* renamed from: i */
    public UploadRuleAnswerAdapter.AbstractC0715a f12315i;

    /* renamed from: j */
    public RecyclerView f12316j;

    /* renamed from: k */
    public UploadRuleAnswerOptionAdapter f12317k;

    /* compiled from: UploadRuleAnswerVHDelegate.java */
    /* renamed from: e.c.a.e.a2$a */
    /* loaded from: classes.dex */
    public class C4082a implements BaseListViewAdapter.AbstractC0888a<UploadRuleAnswerOptionBean> {
        public C4082a() {
        }

        /* renamed from: a  reason: avoid collision after fix types in other method */
        public void mo9802a(View view, UploadRuleAnswerOptionBean uploadRuleAnswerOptionBean, int i) {
            try {
                int itemCount = UploadRuleAnswerVHDelegate.this.f12317k.getItemCount();
                List<UploadRuleAnswerOptionBean> items = UploadRuleAnswerVHDelegate.this.f12317k.getItems();
                int i2 = 0;
                while (true) {
                    boolean z = true;
                    if (i2 >= itemCount) {
                        break;
                    }
                    UploadRuleAnswerOptionBean uploadRuleAnswerOptionBean2 = items.get(i2);
                    uploadRuleAnswerOptionBean2.setAnswerCorrect(true);
                    if (UploadRuleAnswerVHDelegate.this.m9230c().getType() != 1) {
                        if (i2 != i) {
                            z = false;
                        }
                        uploadRuleAnswerOptionBean2.setChecked(z);
                    } else if (i2 == i) {
                        if (uploadRuleAnswerOptionBean2.isChecked()) {
                            z = false;
                        }
                        uploadRuleAnswerOptionBean2.setChecked(z);
                    }
                    i2++;
                }
                UploadRuleAnswerVHDelegate.this.f12317k.notifyDataSetChanged();
                for (UploadRuleAnswerOptionBean uploadRuleAnswerOptionBean3 : items) {
                    if (uploadRuleAnswerOptionBean3.isChecked()) {
                        UploadRuleAnswerVHDelegate.this.f12314h.setEnabled(true);
                        return;
                    }
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }

    public UploadRuleAnswerVHDelegate(UploadRuleAnswerAdapter.AbstractC0715a aVar) {
        this.f12315i = aVar;
    }

    /* renamed from: c */
    public /* synthetic */ void m10174c(View view) {
        try {
            int itemCount = this.f12317k.getItemCount();
            List<UploadRuleAnswerOptionBean> items = this.f12317k.getItems();
            for (int i = 0; i < itemCount; i++) {
                UploadRuleAnswerOptionBean uploadRuleAnswerOptionBean = items.get(i);
                if (uploadRuleAnswerOptionBean.isChecked() && uploadRuleAnswerOptionBean.getCheck() == 0) {
                    uploadRuleAnswerOptionBean.setAnswerCorrect(false);
                }
            }
            for (UploadRuleAnswerOptionBean uploadRuleAnswerOptionBean2 : items) {
                if ((uploadRuleAnswerOptionBean2.isChecked() && uploadRuleAnswerOptionBean2.getCheck() == 0) || (!uploadRuleAnswerOptionBean2.isChecked() && uploadRuleAnswerOptionBean2.getCheck() == 1)) {
                    ToastUtil.m9102c(m9232b(), m9232b().getString(R.string.str_answer_error_hint));
                    this.f12317k.notifyDataSetChanged();
                    return;
                }
            }
            if (this.f12315i != null) {
                this.f12315i.mo10185a(view, m9230c(), m9229d());
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegateImpl
    /* renamed from: e */
    public int mo9228e() {
        return R.layout.item_upload_rule_answer;
    }

    /* renamed from: b */
    public final void m10176b(View view) {
        this.f12313g = (TextView) view.findViewById(R.id.tv_title);
        this.f12314h = (TextView) view.findViewById(R.id.btn_next);
        this.f12314h.setEnabled(false);
        this.f12314h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                UploadRuleAnswerVHDelegate.this.m10174c(view2);
            }
        });
        this.f12316j = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.f12316j.setLayoutManager(RecyclerViewUtil.m9212a(m9232b()));
        this.f12316j.addItemDecoration(new SpacesItemDecoration(0, DpUtil.m9101a(m9232b(), 35)));
        this.f12317k = new UploadRuleAnswerOptionAdapter();
        this.f12316j.setAdapter(this.f12317k);
        this.f12317k.setOnItemClickListener(new C4082a());
    }

    @Override // p067e.p130f.p131a.p133b.VHDelegate
    /* renamed from: a */
    public void mo9237a(View view) {
        m10176b(view);
    }

    /* renamed from: a  reason: avoid collision after fix types in other method */
    public void mo9233a(UploadRuleAnswerItemBean uploadRuleAnswerItemBean, int i) {
        super.mo9233a((UploadRuleAnswerVHDelegate) uploadRuleAnswerItemBean, i);
        if (uploadRuleAnswerItemBean != null) {
            try {
                this.f12313g.setText(CustomWordUtil.m9462a(uploadRuleAnswerItemBean.getTitle()));
                this.f12317k.refreshAddItems(uploadRuleAnswerItemBean.getItem());
                if (i == m9236a().getItemCount() - 1) {
                    this.f12314h.setText(m9232b().getString(R.string.str_submit));
                } else {
                    this.f12314h.setText(m9232b().getString(R.string.str_next_question));
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}
