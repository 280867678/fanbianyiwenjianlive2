package e.c.a.e;

import android.support.v7.widget.RecyclerView;
import android.view.View;
import android.widget.TextView;
import com.blmvl.blvl.adapter.UploadRuleAnswerAdapter;
import com.blmvl.blvl.adapter.UploadRuleAnswerOptionAdapter;
import com.blmvl.blvl.bean.UploadRuleAnswerItemBean;
import com.blmvl.blvl.bean.UploadRuleAnswerOptionBean;
import com.comod.baselib.list.BaseListViewAdapter;
import com.comod.baselib.util.SpacesItemDecoration;
import e.f.a.b.d;
import e.f.a.d.d0;
import e.f.a.d.m0;
import e.f.a.d.n;
import java.util.List;
import me.pzyhe.gdlrup.R;

/* compiled from: UploadRuleAnswerVHDelegate.java */
/* loaded from: classes.dex */
public class a2 extends d<UploadRuleAnswerItemBean> {

    /* renamed from: g  reason: collision with root package name */
    public TextView f8058g;

    /* renamed from: h  reason: collision with root package name */
    public TextView f8059h;

    /* renamed from: i  reason: collision with root package name */
    public UploadRuleAnswerAdapter.a f8060i;
    public RecyclerView j;
    public UploadRuleAnswerOptionAdapter k;

    /* compiled from: UploadRuleAnswerVHDelegate.java */
    /* loaded from: classes.dex */
    public class a implements BaseListViewAdapter.a<UploadRuleAnswerOptionBean> {
        public a() {
        }

        public void a(View view, UploadRuleAnswerOptionBean uploadRuleAnswerOptionBean, int i2) {
            try {
                int itemCount = a2.this.k.getItemCount();
                List<UploadRuleAnswerOptionBean> items = a2.this.k.getItems();
                int i3 = 0;
                while (true) {
                    boolean z = true;
                    if (i3 >= itemCount) {
                        break;
                    }
                    UploadRuleAnswerOptionBean uploadRuleAnswerOptionBean2 = items.get(i3);
                    uploadRuleAnswerOptionBean2.setAnswerCorrect(true);
                    if (a2.this.c().getType() != 1) {
                        if (i3 != i2) {
                            z = false;
                        }
                        uploadRuleAnswerOptionBean2.setChecked(z);
                    } else if (i3 == i2) {
                        if (uploadRuleAnswerOptionBean2.isChecked()) {
                            z = false;
                        }
                        uploadRuleAnswerOptionBean2.setChecked(z);
                    }
                    i3++;
                }
                a2.this.k.notifyDataSetChanged();
                for (UploadRuleAnswerOptionBean uploadRuleAnswerOptionBean3 : items) {
                    if (uploadRuleAnswerOptionBean3.isChecked()) {
                        a2.this.f8059h.setEnabled(true);
                        return;
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public a2(UploadRuleAnswerAdapter.a aVar) {
        this.f8060i = aVar;
    }

    public /* synthetic */ void c(View view) {
        try {
            int itemCount = this.k.getItemCount();
            List<UploadRuleAnswerOptionBean> items = this.k.getItems();
            for (int i2 = 0; i2 < itemCount; i2++) {
                UploadRuleAnswerOptionBean uploadRuleAnswerOptionBean = items.get(i2);
                if (uploadRuleAnswerOptionBean.isChecked() && uploadRuleAnswerOptionBean.getCheck() == 0) {
                    uploadRuleAnswerOptionBean.setAnswerCorrect(false);
                }
            }
            for (UploadRuleAnswerOptionBean uploadRuleAnswerOptionBean2 : items) {
                if ((uploadRuleAnswerOptionBean2.isChecked() && uploadRuleAnswerOptionBean2.getCheck() == 0) || (!uploadRuleAnswerOptionBean2.isChecked() && uploadRuleAnswerOptionBean2.getCheck() == 1)) {
                    m0.c(b(), b().getString(R.string.str_answer_error_hint));
                    this.k.notifyDataSetChanged();
                    return;
                }
            }
            if (this.f8060i != null) {
                this.f8060i.a(view, c(), d());
            }
        } catch (Exception e2) {
            e2.printStackTrace();
        }
    }

    @Override // e.f.a.b.d
    public int e() {
        return R.layout.item_upload_rule_answer;
    }

    public final void b(View view) {
        this.f8058g = (TextView) view.findViewById(R.id.tv_title);
        this.f8059h = (TextView) view.findViewById(R.id.btn_next);
        this.f8059h.setEnabled(false);
        this.f8059h.setOnClickListener(new View.OnClickListener() { // from class: e.c.a.e.k
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                a2.this.c(view2);
            }
        });
        this.j = (RecyclerView) view.findViewById(R.id.recyclerView);
        this.j.setLayoutManager(d0.a(b()));
        this.j.addItemDecoration(new SpacesItemDecoration(0, n.a(b(), 35)));
        this.k = new UploadRuleAnswerOptionAdapter();
        this.j.setAdapter(this.k);
        this.k.setOnItemClickListener(new a());
    }

    @Override // e.f.a.b.c
    public void a(View view) {
        b(view);
    }

    public void a(UploadRuleAnswerItemBean uploadRuleAnswerItemBean, int i2) {
        super.a((a2) uploadRuleAnswerItemBean, i2);
        if (uploadRuleAnswerItemBean != null) {
            try {
                this.f8058g.setText(e.c.a.k.n.a(uploadRuleAnswerItemBean.getTitle()));
                this.k.refreshAddItems(uploadRuleAnswerItemBean.getItem());
                if (i2 == a().getItemCount() - 1) {
                    this.f8059h.setText(b().getString(R.string.str_submit));
                } else {
                    this.f8059h.setText(b().getString(R.string.str_next_question));
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }
}
