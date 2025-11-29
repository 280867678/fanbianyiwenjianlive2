package com.limit.cache.p343ui.page.shortVideo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.gyf.immersionbar.C5062h;
import com.gyf.immersionbar.EnumC5054b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.TagListAdapter;
import com.limit.shortvideo.p348dc.TagData;
import com.limit.shortvideo.p348dc.TagList;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p091j.C1425a;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1460w;
import p063c.p242k.p243a.p244e.AbstractC3141d;
import p063c.p242k.p243a.p244e.C3140c;
import p423f.p427s.C7143l;
import p423f.p427s.C7151t;
import p423f.p437x.p438b.AbstractC7209l;
import p423f.p437x.p439c.AbstractC7236m;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoTagActivity */
/* loaded from: classes.dex */
public final class ShortVideoTagActivity extends BaseActivity {

    /* renamed from: u */
    private TagListAdapter f22193u;

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoTagActivity$a */
    /* loaded from: classes.dex */
    public static final class C6038a extends AbstractC3141d<Object> {
        C6038a() {
            super(ShortVideoTagActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: e */
        public void mo10575e(String str) {
            ShortVideoTagActivity.this.setResult(-1);
            ShortVideoTagActivity.this.finish();
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: g */
        protected void mo10577g(Object obj) {
            C7234l.m30617e(obj, "tag");
            C1460w.f6870a.mo6781d(C1425a.f6832c, Boolean.FALSE);
            ShortVideoTagActivity.this.setResult(-1);
            ShortVideoTagActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoTagActivity$b */
    /* loaded from: classes.dex */
    public static final class C6039b extends AbstractC7236m implements AbstractC7209l<TagList, CharSequence> {

        /* renamed from: b */
        public static final C6039b f22195b = new C6039b();

        C6039b() {
            super(1);
        }

        @Override // p423f.p437x.p438b.AbstractC7209l
        /* renamed from: d */
        public final CharSequence mo21298a(TagList tagList) {
            return tagList.getId();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoTagActivity$c */
    /* loaded from: classes.dex */
    public static final class C6040c extends AbstractC3141d<TagData> {
        C6040c() {
            super(ShortVideoTagActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3141d
        /* renamed from: i */
        public void mo10577g(TagData tagData) {
            List<TagList> data;
            C7234l.m30617e(tagData, "tag");
            List<TagList> list = tagData.getList();
            if (!list.isEmpty()) {
                ((RecyclerView) ShortVideoTagActivity.this.findViewById(R$id.recyclerView)).setVisibility(0);
                TagListAdapter tagListAdapter = ShortVideoTagActivity.this.f22193u;
                if (tagListAdapter == null) {
                    return;
                }
                tagListAdapter.setNewData(list);
                return;
            }
            TagListAdapter tagListAdapter2 = ShortVideoTagActivity.this.f22193u;
            Boolean bool = null;
            if (tagListAdapter2 != null && (data = tagListAdapter2.getData()) != null) {
                bool = Boolean.valueOf(data.isEmpty());
            }
            C7234l.m30615c(bool);
            if (!bool.booleanValue()) {
                return;
            }
            ((RecyclerView) ShortVideoTagActivity.this.findViewById(R$id.recyclerView)).setVisibility(8);
            ShortVideoTagActivity.this.findViewById(R$id.layoutEmptyView).setVisibility(0);
            ShortVideoTagActivity shortVideoTagActivity = ShortVideoTagActivity.this;
            int i = R$id.btnView;
            ((Button) shortVideoTagActivity.findViewById(i)).setEnabled(true);
            ((Button) ShortVideoTagActivity.this.findViewById(i)).setText("立即观看");
        }
    }

    /* renamed from: H0 */
    private final void m26463H0() {
        List<TagList> data;
        TagListAdapter tagListAdapter = this.f22193u;
        String str = null;
        if (tagListAdapter != null && (data = tagListAdapter.getData()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : data) {
                if (((TagList) obj).isSelect()) {
                    arrayList.add(obj);
                }
            }
            str = C7151t.m30499A(arrayList, ",", null, null, 0, null, C6039b.f22195b, 30, null);
        }
        C3140c.m14823c().mo10594o(String.valueOf(str)).mo24599k(C1459v.m7424f(this)).mo24598d(new C6038a());
    }

    /* renamed from: I0 */
    private final void m26464I0() {
        C3140c.m14823c().mo10590k().mo24599k(C1459v.m7424f(this)).mo24598d(new C6040c());
    }

    /* renamed from: J0 */
    private final void m26465J0() {
        C5062h.m22686q0(this).mo18431D(EnumC5054b.FLAG_HIDE_STATUS_BAR).mo18437O(R.color.white).mo18439Q(true).mo18432E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00af, code lost:
        if (r3 == 5) goto L22;
     */
    /* renamed from: O0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m26470O0(ShortVideoTagActivity shortVideoTagActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<TagList> data;
        int i2;
        Integer valueOf;
        List<TagList> data2;
        List<TagList> data3;
        int i3;
        TagList item;
        C7234l.m30617e(shortVideoTagActivity, "this$0");
        TagListAdapter tagListAdapter = shortVideoTagActivity.f22193u;
        Integer num = null;
        int i4 = 0;
        if (tagListAdapter == null || (data = tagListAdapter.getData()) == null) {
            valueOf = null;
        } else {
            if (data.isEmpty()) {
                i2 = 0;
            } else {
                i2 = 0;
                for (TagList tagList : data) {
                    if (tagList.isSelect() && (i2 = i2 + 1) < 0) {
                        C7143l.m30493n();
                    }
                }
            }
            valueOf = Integer.valueOf(i2);
        }
        C7234l.m30615c(valueOf);
        boolean z = true;
        if (valueOf.intValue() < 5) {
            TagListAdapter tagListAdapter2 = shortVideoTagActivity.f22193u;
            TagList item2 = tagListAdapter2 == null ? null : tagListAdapter2.getItem(i);
            if (item2 != null) {
                TagListAdapter tagListAdapter3 = shortVideoTagActivity.f22193u;
                item2.setSelect(!((tagListAdapter3 == null || (item = tagListAdapter3.getItem(i)) == null || !item.isSelect()) ? false : true));
            }
            Button button = (Button) shortVideoTagActivity.findViewById(R$id.btnView);
            TagListAdapter tagListAdapter4 = shortVideoTagActivity.f22193u;
            if (tagListAdapter4 != null && (data3 = tagListAdapter4.getData()) != null) {
                if (data3.isEmpty()) {
                    i3 = 0;
                } else {
                    i3 = 0;
                    for (TagList tagList2 : data3) {
                        if (tagList2.isSelect() && (i3 = i3 + 1) < 0) {
                            C7143l.m30493n();
                        }
                    }
                }
            }
            z = false;
            button.setEnabled(z);
        } else {
            ((Button) shortVideoTagActivity.findViewById(R$id.btnView)).setEnabled(true);
            TagListAdapter tagListAdapter5 = shortVideoTagActivity.f22193u;
            TagList item3 = tagListAdapter5 == null ? null : tagListAdapter5.getItem(i);
            if (item3 != null) {
                item3.setSelect(false);
            }
        }
        TagListAdapter tagListAdapter6 = shortVideoTagActivity.f22193u;
        if (tagListAdapter6 != null) {
            tagListAdapter6.notifyDataSetChanged();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("立即观看(");
        TagListAdapter tagListAdapter7 = shortVideoTagActivity.f22193u;
        if (tagListAdapter7 != null && (data2 = tagListAdapter7.getData()) != null) {
            if (!data2.isEmpty()) {
                for (TagList tagList3 : data2) {
                    if (tagList3.isSelect() && (i4 = i4 + 1) < 0) {
                        C7143l.m30493n();
                    }
                }
            }
            num = Integer.valueOf(i4);
        }
        sb.append(num);
        sb.append("/5)");
        ((Button) shortVideoTagActivity.findViewById(R$id.btnView)).setText(sb.toString());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: P0 */
    public static final void m26471P0(ShortVideoTagActivity shortVideoTagActivity, View view) {
        List<TagList> data;
        C7234l.m30617e(shortVideoTagActivity, "this$0");
        TagListAdapter tagListAdapter = shortVideoTagActivity.f22193u;
        boolean z = false;
        if (tagListAdapter != null && (data = tagListAdapter.getData()) != null && data.size() == 0) {
            z = true;
        }
        if (!z) {
            shortVideoTagActivity.m26463H0();
            return;
        }
        C1460w.f6870a.mo6781d(C1425a.f6832c, Boolean.FALSE);
        shortVideoTagActivity.setResult(-1);
        shortVideoTagActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public static final void m26472Q0(ShortVideoTagActivity shortVideoTagActivity, View view) {
        List<TagList> data;
        C7234l.m30617e(shortVideoTagActivity, "this$0");
        TagListAdapter tagListAdapter = shortVideoTagActivity.f22193u;
        boolean z = false;
        if (tagListAdapter != null && (data = tagListAdapter.getData()) != null && data.size() == 0) {
            z = true;
        }
        if (z) {
            C1460w.f6870a.mo6781d(C1425a.f6832c, Boolean.FALSE);
            shortVideoTagActivity.setResult(-1);
        }
        shortVideoTagActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m26473R0(ShortVideoTagActivity shortVideoTagActivity, View view) {
        C7234l.m30617e(shortVideoTagActivity, "this$0");
        shortVideoTagActivity.m26464I0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_short_video_tag);
        m26465J0();
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(new FlexboxLayoutManager(this));
        this.f22193u = new TagListAdapter(R.layout.item_tag_flow2);
        ((RecyclerView) findViewById(i)).setAdapter(this.f22193u);
        TagListAdapter tagListAdapter = this.f22193u;
        if (tagListAdapter != null) {
            tagListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.shortVideo.p
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    ShortVideoTagActivity.m26470O0(ShortVideoTagActivity.this, baseQuickAdapter, view, i2);
                }
            });
        }
        ((Button) findViewById(R$id.btnView)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoTagActivity.m26471P0(ShortVideoTagActivity.this, view);
            }
        });
        ((ImageView) findViewById(R$id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoTagActivity.m26472Q0(ShortVideoTagActivity.this, view);
            }
        });
        findViewById(R$id.layoutEmptyView).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoTagActivity.m26473R0(ShortVideoTagActivity.this, view);
            }
        });
        m26464I0();
    }
}
