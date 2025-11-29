package com.limit.cache.p348ui.page.shortVideo;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.google.android.flexbox.FlexboxLayoutManager;
import com.gyf.immersionbar.C5160h;
import com.gyf.immersionbar.EnumC5152b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.TagListAdapter;
import com.limit.shortvideo.p352dc.TagData;
import com.limit.shortvideo.p352dc.TagList;
import com.p490wr.p491xf0493707.R;
import java.util.ArrayList;
import java.util.List;
import p063c.p089d.p090a.p091j.C1452a;
import p063c.p089d.p090a.p093l.C1493w;
import p063c.p089d.p090a.p093l.C1495y;
import p063c.p244l.p245a.p246e.AbstractC3183d;
import p063c.p244l.p245a.p246e.C3182c;
import p426f.p430s.C7512l;
import p426f.p430s.C7520t;
import p426f.p440x.p441b.AbstractC7578l;
import p426f.p440x.p442c.AbstractC7605m;
import p426f.p440x.p442c.C7603l;

/* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoTagActivity */
/* loaded from: classes.dex */
public final class ShortVideoTagActivity extends BaseActivity {

    /* renamed from: u */
    private TagListAdapter f25041u;

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoTagActivity$a */
    /* loaded from: classes.dex */
    public static final class C6377a extends AbstractC3183d<Object> {
        C6377a() {
            super(ShortVideoTagActivity.this, true);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: e */
        public void mo5613e(String str) {
            ShortVideoTagActivity.this.setResult(-1);
            ShortVideoTagActivity.this.finish();
        }

        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: g */
        protected void mo5611g(Object obj) {
            C7603l.m1980e(obj, "tag");
            C1495y.f6883a.m21624d(C1452a.f6831c, Boolean.FALSE);
            ShortVideoTagActivity.this.setResult(-1);
            ShortVideoTagActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoTagActivity$b */
    /* loaded from: classes.dex */
    public static final class C6378b extends AbstractC7605m implements AbstractC7578l<TagList, CharSequence> {

        /* renamed from: b */
        public static final C6378b f25043b = new C6378b();

        C6378b() {
            super(1);
        }

        @Override // p426f.p440x.p441b.AbstractC7578l
        /* renamed from: d */
        public final CharSequence mo368a(TagList tagList) {
            return tagList.getId();
        }
    }

    /* renamed from: com.limit.cache.ui.page.shortVideo.ShortVideoTagActivity$c */
    /* loaded from: classes.dex */
    public static final class C6379c extends AbstractC3183d<TagData> {
        C6379c() {
            super(ShortVideoTagActivity.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // p063c.p244l.p245a.p246e.AbstractC3183d
        /* renamed from: i */
        public void mo5611g(TagData tagData) {
            List<TagList> data;
            C7603l.m1980e(tagData, "tag");
            List<TagList> list = tagData.getList();
            if (!list.isEmpty()) {
                ((RecyclerView) ShortVideoTagActivity.this.findViewById(R$id.recyclerView)).setVisibility(0);
                TagListAdapter tagListAdapter = ShortVideoTagActivity.this.f25041u;
                if (tagListAdapter == null) {
                    return;
                }
                tagListAdapter.setNewData(list);
                return;
            }
            TagListAdapter tagListAdapter2 = ShortVideoTagActivity.this.f25041u;
            Boolean bool = null;
            if (tagListAdapter2 != null && (data = tagListAdapter2.getData()) != null) {
                bool = Boolean.valueOf(data.isEmpty());
            }
            C7603l.m1982c(bool);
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

    /* renamed from: R0 */
    private final void m5624R0() {
        List<TagList> data;
        TagListAdapter tagListAdapter = this.f25041u;
        String str = null;
        if (tagListAdapter != null && (data = tagListAdapter.getData()) != null) {
            ArrayList arrayList = new ArrayList();
            for (Object obj : data) {
                if (((TagList) obj).isSelect()) {
                    arrayList.add(obj);
                }
            }
            str = C7520t.m2083C(arrayList, ",", null, null, 0, null, C6378b.f25043b, 30, null);
        }
        C3182c.m15947d().m15917v(String.valueOf(str)).m2583k(C1493w.m21634f(this)).mo2505d(new C6377a());
    }

    /* renamed from: S0 */
    private final void m5623S0() {
        C3182c.m15947d().m15924o().m2583k(C1493w.m21634f(this)).mo2505d(new C6379c());
    }

    /* renamed from: T0 */
    private final void m5622T0() {
        C5160h.m9301q0(this).m9356D(EnumC5152b.FLAG_HIDE_STATUS_BAR).m9345O(R.color.white).m9343Q(true).m9355E();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Code restructure failed: missing block: B:56:0x00af, code lost:
        if (r3 == 5) goto L22;
     */
    /* renamed from: Y0 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void m5617Y0(ShortVideoTagActivity shortVideoTagActivity, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        List<TagList> data;
        int i2;
        Integer valueOf;
        List<TagList> data2;
        List<TagList> data3;
        int i3;
        TagList item;
        C7603l.m1980e(shortVideoTagActivity, "this$0");
        TagListAdapter tagListAdapter = shortVideoTagActivity.f25041u;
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
                        C7512l.m2092o();
                    }
                }
            }
            valueOf = Integer.valueOf(i2);
        }
        C7603l.m1982c(valueOf);
        boolean z = true;
        if (valueOf.intValue() < 5) {
            TagListAdapter tagListAdapter2 = shortVideoTagActivity.f25041u;
            TagList item2 = tagListAdapter2 == null ? null : tagListAdapter2.getItem(i);
            if (item2 != null) {
                TagListAdapter tagListAdapter3 = shortVideoTagActivity.f25041u;
                item2.setSelect(!((tagListAdapter3 == null || (item = tagListAdapter3.getItem(i)) == null || !item.isSelect()) ? false : true));
            }
            Button button = (Button) shortVideoTagActivity.findViewById(R$id.btnView);
            TagListAdapter tagListAdapter4 = shortVideoTagActivity.f25041u;
            if (tagListAdapter4 != null && (data3 = tagListAdapter4.getData()) != null) {
                if (data3.isEmpty()) {
                    i3 = 0;
                } else {
                    i3 = 0;
                    for (TagList tagList2 : data3) {
                        if (tagList2.isSelect() && (i3 = i3 + 1) < 0) {
                            C7512l.m2092o();
                        }
                    }
                }
            }
            z = false;
            button.setEnabled(z);
        } else {
            ((Button) shortVideoTagActivity.findViewById(R$id.btnView)).setEnabled(true);
            TagListAdapter tagListAdapter5 = shortVideoTagActivity.f25041u;
            TagList item3 = tagListAdapter5 == null ? null : tagListAdapter5.getItem(i);
            if (item3 != null) {
                item3.setSelect(false);
            }
        }
        TagListAdapter tagListAdapter6 = shortVideoTagActivity.f25041u;
        if (tagListAdapter6 != null) {
            tagListAdapter6.notifyDataSetChanged();
        }
        StringBuilder sb = new StringBuilder();
        sb.append("立即观看(");
        TagListAdapter tagListAdapter7 = shortVideoTagActivity.f25041u;
        if (tagListAdapter7 != null && (data2 = tagListAdapter7.getData()) != null) {
            if (!data2.isEmpty()) {
                for (TagList tagList3 : data2) {
                    if (tagList3.isSelect() && (i4 = i4 + 1) < 0) {
                        C7512l.m2092o();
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
    /* renamed from: Z0 */
    public static final void m5616Z0(ShortVideoTagActivity shortVideoTagActivity, View view) {
        List<TagList> data;
        C7603l.m1980e(shortVideoTagActivity, "this$0");
        TagListAdapter tagListAdapter = shortVideoTagActivity.f25041u;
        boolean z = false;
        if (tagListAdapter != null && (data = tagListAdapter.getData()) != null && data.size() == 0) {
            z = true;
        }
        if (!z) {
            shortVideoTagActivity.m5624R0();
            return;
        }
        C1495y.f6883a.m21624d(C1452a.f6831c, Boolean.FALSE);
        shortVideoTagActivity.setResult(-1);
        shortVideoTagActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a1 */
    public static final void m5615a1(ShortVideoTagActivity shortVideoTagActivity, View view) {
        List<TagList> data;
        C7603l.m1980e(shortVideoTagActivity, "this$0");
        TagListAdapter tagListAdapter = shortVideoTagActivity.f25041u;
        boolean z = false;
        if (tagListAdapter != null && (data = tagListAdapter.getData()) != null && data.size() == 0) {
            z = true;
        }
        if (z) {
            C1495y.f6883a.m21624d(C1452a.f6831c, Boolean.FALSE);
            shortVideoTagActivity.setResult(-1);
        }
        shortVideoTagActivity.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: b1 */
    public static final void m5614b1(ShortVideoTagActivity shortVideoTagActivity, View view) {
        C7603l.m1980e(shortVideoTagActivity, "this$0");
        shortVideoTagActivity.m5623S0();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_short_video_tag);
        m5622T0();
        int i = R$id.recyclerView;
        ((RecyclerView) findViewById(i)).setLayoutManager(new FlexboxLayoutManager(this));
        this.f25041u = new TagListAdapter(R.layout.item_tag_flow2);
        ((RecyclerView) findViewById(i)).setAdapter(this.f25041u);
        TagListAdapter tagListAdapter = this.f25041u;
        if (tagListAdapter != null) {
            tagListAdapter.setOnItemClickListener(new BaseQuickAdapter.OnItemClickListener() { // from class: com.limit.cache.ui.page.shortVideo.e0
                @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemClickListener
                public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                    ShortVideoTagActivity.m5617Y0(ShortVideoTagActivity.this, baseQuickAdapter, view, i2);
                }
            });
        }
        ((Button) findViewById(R$id.btnView)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.c0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoTagActivity.m5616Z0(ShortVideoTagActivity.this, view);
            }
        });
        ((ImageView) findViewById(R$id.iv_close)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoTagActivity.m5615a1(ShortVideoTagActivity.this, view);
            }
        });
        findViewById(R$id.layoutEmptyView).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.shortVideo.f0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ShortVideoTagActivity.m5614b1(ShortVideoTagActivity.this, view);
            }
        });
        m5623S0();
    }
}
