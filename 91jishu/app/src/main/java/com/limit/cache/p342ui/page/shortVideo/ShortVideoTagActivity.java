package com.limit.cache.p342ui.page.shortVideo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.gyf.immersionbar.C5087h;
import com.gyf.immersionbar.EnumC5079b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.TagListAdapter;
import com.limit.shortvideo.p347dc.TagData;
import com.limit.shortvideo.p347dc.TagList;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p091j.C1443a;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1478w;
import p063c.p242k.p243a.p244e.AbstractC3159d;
import p063c.p242k.p243a.p244e.C3158c;
import p421f.p425s.C7170l;
import p421f.p425s.C7178t;
import p421f.p435x.p436b.AbstractC7236l;
import p421f.p435x.p437c.AbstractC7263m;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoTagActivity */
/* loaded from: classes.dex */
public final class ShortVideoTagActivity extends BaseActivity {

    /* renamed from: u */
    private TagListAdapter f24345u;

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoTagActivity$a */
    /* loaded from: classes.dex */
    public static final class C6065a extends AbstractC3159d<Object> {
        C6065a() {
            super(ShortVideoTagActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: e */
        public void mo5438e(String str) {
            ShortVideoTagActivity.this.setResult(-1);
            ShortVideoTagActivity.this.finish();
        }

        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: g */
        protected void mo5436g(Object obj) {
            C7261l.m1863e(obj, "tag");
            C1478w.f6876a.m20612d(C1443a.f6838c, Boolean.FALSE);
            ShortVideoTagActivity.this.setResult(-1);
            ShortVideoTagActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoTagActivity$b */
    /* loaded from: classes.dex */
    public static final class C6066b extends AbstractC7263m implements AbstractC7236l<TagList, CharSequence> {

        /* renamed from: b */
        public static final C6066b f24347b = new C6066b();

        C6066b() {
            super(1);
        }

        @Override // p421f.p435x.p436b.AbstractC7236l
        /* renamed from: d */
        public final CharSequence mo336a(TagList tagList) {
            return tagList.getId();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoTagActivity$c */
    /* loaded from: classes.dex */
    public static final class C6067c extends AbstractC3159d<TagData> {
        C6067c() {
            super(ShortVideoTagActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p242k.p243a.p244e.AbstractC3159d
        /* renamed from: i */
        public void mo5436g(TagData tagData) {
            List<TagList> data;
            C7261l.m1863e(tagData, "tag");
            List<TagList> list = tagData.getList();
            if (!list.isEmpty()) {
                ((RecyclerView) ShortVideoTagActivity.this.findViewById(R$id.recyclerView)).setVisibility(0);
                TagListAdapter tagListAdapter = ShortVideoTagActivity.this.f24345u;
                if (tagListAdapter == null) {
                    return;
                }
                tagListAdapter.setNewData(list);
                return;
            }
            TagListAdapter tagListAdapter2 = ShortVideoTagActivity.this.f24345u;
            Boolean bool = null;
            if (tagListAdapter2 != null && (data = tagListAdapter2.getData()) != null) {
                bool = Boolean.valueOf(data.isEmpty());
            }
            C7261l.m1865c(bool);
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
    private final void m5449H0() {
        List<TagList> data;
        TagListAdapter tagListAdapter = this.f24345u;
        String str = null;
        if (tagListAdapter != null && (data = tagListAdapter.getData()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : data) {
                if (((TagList) obj).isSelect()) {
                    arrayList.add(obj);
                }
            }
            str = C7178t.m1967A(arrayList, ",", null, null, 0, null, C6066b.f24347b, 30, null);
        }
        C3158c.m14947c().m14928o(String.valueOf(str)).m2454k(C1477v.m20621f(this)).mo2376d(new C6065a());
    }

    /* renamed from: I0 */
    private final void m5448I0() {
        C3158c.m14947c().m14932k().m2454k(C1477v.m20621f(this)).mo2376d(new C6067c());
    }

    /* renamed from: J0 */
    private final void m5447J0() {
        C5087h.m8391q0(this).m8446D(EnumC5079b.FLAG_HIDE_STATUS_BAR).m8435O(R.color.white).m8433Q(true).m8445E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00af, code lost:
        if (r3 == 5) goto L22;
     */
    /* renamed from: O0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m5442O0(ShortVideoTagActivity shortVideoTagActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<TagList> data;
        int i2;
        Integer valueOf;
        List<TagList> data2;
        List<TagList> data3;
        int i3;
        TagList item;
        C7261l.m1863e(shortVideoTagActivity, "this$0");
        TagListAdapter tagListAdapter = shortVideoTagActivity.f24345u;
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
                        C7170l.m1973n();
                    }
                }
            }
            valueOf = Integer.valueOf(i2);
        }
        C7261l.m1865c(valueOf);
        boolean z = true;
        if (valueOf.intValue() < 5) {
            TagListAdapter tagListAdapter2 = shortVideoTagActivity.f24345u;
            TagList item2 = tagListAdapter2 == null ? null : tagListAdapter2.getItem(i);
            if (item2 != null) {
                TagListAdapter tagListAdapter3 = shortVideoTagActivity.f24345u;
                item2.setSelect(!((tagListAdapter3 == null || (item = tagListAdapter3.getItem(i)) == null || !item.isSelect()) ? false : true));
            }
            Button button = (Button) shortVideoTagActivity.findViewById(R$id.btnView);
            TagListAdapter tagListAdapter4 = shortVideoTagActivity.f24345u;
            if (tagListAdapter4 != null && (data3 = tagListAdapter4.getData()) != null) {
                if (data3.isEmpty()) {
                    i3 = 0;
                } else {
                    i3 = 0;
                    for (TagList tagList2 : data3) {
                        if (tagList2.isSelect() && (i3 = i3 + 1) < 0) {
                            C7170l.m1973n();
                        }
                    }
                }
            }
            z = false;
            button.setEnabled(z);
        } else {
            ((Button) shortVideoTagActivity.findViewById(R$id.btnView)).setEnabled(true);
            TagListAdapter tagListAdapter5 = shortVideoTagActivity.f24345u;
            TagList item3 = tagListAdapter5 == null ? null : tagListAdapter5.getItem(i);
            if (item3 != null) {
                item3.setSelect(false);
            }
        }
        TagListAdapter tagListAdapter6 = shortVideoTagActivity.f24345u;
        if (tagListAdapter6 != null) {
            tagListAdapter6.notifyDataSetChanged();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("立即观看(");
        TagListAdapter tagListAdapter7 = shortVideoTagActivity.f24345u;
        if (tagListAdapter7 != null && (data2 = tagListAdapter7.getData()) != null) {
            if (!data2.isEmpty()) {
                for (TagList tagList3 : data2) {
                    if (tagList3.isSelect() && (i4 = i4 + 1) < 0) {
                        C7170l.m1973n();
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
    public static final void m5441P0(ShortVideoTagActivity shortVideoTagActivity, View view) {
        List<TagList> data;
        C7261l.m1863e(shortVideoTagActivity, "this$0");
        TagListAdapter tagListAdapter = shortVideoTagActivity.f24345u;
        boolean z = false;
        if (tagListAdapter != null && (data = tagListAdapter.getData()) != null && data.size() == 0) {
            z = true;
        }
        if (!z) {
            shortVideoTagActivity.m5449H0();
            return;
        }
        C1478w.f6876a.m20612d(C1443a.f6838c, Boolean.FALSE);
        shortVideoTagActivity.setResult(-1);
        shortVideoTagActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: Q0 */
    public static final void m5440Q0(ShortVideoTagActivity shortVideoTagActivity, View view) {
        List<TagList> data;
        C7261l.m1863e(shortVideoTagActivity, "this$0");
        TagListAdapter tagListAdapter = shortVideoTagActivity.f24345u;
        boolean z = false;
        if (tagListAdapter != null && (data = tagListAdapter.getData()) != null && data.size() == 0) {
            z = true;
        }
        if (z) {
            C1478w.f6876a.m20612d(C1443a.f6838c, Boolean.FALSE);
            shortVideoTagActivity.setResult(-1);
        }
        shortVideoTagActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: R0 */
    public static final void m5439R0(ShortVideoTagActivity shortVideoTagActivity, View view) {
        C7261l.m1863e(shortVideoTagActivity, "this$0");
        shortVideoTagActivity.m5448I0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_short_video_tag);
        m5447J0();
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(new FlexboxLayoutManager(this));
        this.f24345u = new TagListAdapter(R.layout.item_tag_flow2);
        ((RecyclerView) findViewById(i)).setAdapter(this.f24345u);
        TagListAdapter tagListAdapter = this.f24345u;
        if (tagListAdapter != null) {
            tagListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.shortVideo.p
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    ShortVideoTagActivity.m5442O0(ShortVideoTagActivity.this, baseQuickAdapter, view, i2);
                }
            });
        }
        ((Button) findViewById(R$id.btnView)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.n
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoTagActivity.m5441P0(ShortVideoTagActivity.this, view);
            }
        });
        ((ImageView) findViewById(R$id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.o
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoTagActivity.m5440Q0(ShortVideoTagActivity.this, view);
            }
        });
        findViewById(R$id.layoutEmptyView).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoTagActivity.m5439R0(ShortVideoTagActivity.this, view);
            }
        });
        m5448I0();
    }
}
