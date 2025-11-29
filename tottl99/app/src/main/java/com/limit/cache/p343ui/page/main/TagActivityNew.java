package com.limit.cache.p343ui.page.main;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.basics.frame.base.BaseActivity;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.entity.MultiItemEntity;
import com.gyf.immersionbar.C5062h;
import com.limit.cache.ApplicationC5319b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ExpandableItemAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesTag;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p339f.AbstractC5445c;
import com.limit.cache.p339f.C5456i;
import com.p486fq.p000x2d5a7ca1.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1459v;
import p063c.p089d.p090a.p093l.C1465z;
import p423f.p427s.C7141j;
import p423f.p427s.C7151t;
import p423f.p437x.p439c.C7234l;

/* renamed from: com.limit.cache.ui.page.main.TagActivityNew */
/* loaded from: classes.dex */
public final class TagActivityNew extends BaseActivity {

    /* renamed from: u */
    private final ArrayList<VideoTag> f21776u = new ArrayList<>();

    /* renamed from: v */
    private ExpandableItemAdapter f21777v;

    /* renamed from: com.limit.cache.ui.page.main.TagActivityNew$a */
    /* loaded from: classes.dex */
    public static final class C5803a extends AbstractC5445c<ListEntity<MoviesTag>> {
        C5803a() {
            super(TagActivityNew.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p339f.AbstractC5445c
        /* renamed from: j */
        public void mo19264h(ListEntity<MoviesTag> listEntity) {
            C7234l.m30617e(listEntity, "moviesTagListEntity");
            if (listEntity.getList() == null || listEntity.getList().size() == 0) {
                return;
            }
            TagActivityNew.this.mo21511I0(listEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.TagActivityNew$b */
    /* loaded from: classes.dex */
    public static final class C5804b extends GridLayoutManager.AbstractC0642c {

        /* renamed from: b */
        final /* synthetic */ GridLayoutManager f21780b;

        C5804b(GridLayoutManager gridLayoutManager) {
            this.f21780b = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0642c
        public int getSpanSize(int i) {
            ExpandableItemAdapter expandableItemAdapter = TagActivityNew.this.f21777v;
            if (expandableItemAdapter == null) {
                C7234l.m30629q("eAdapter");
                throw null;
            } else if (expandableItemAdapter.getItemViewType(i) != 1) {
                return this.f21780b.mo3668h3();
            } else {
                return 1;
            }
        }
    }

    /* renamed from: H0 */
    private final void m25738H0() {
        C5456i.m24297b().mo21028c().mo24599k(C1459v.m7424f(this)).mo24598d(new C5803a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J0 */
    public static final void m25739J0(TagActivityNew tagActivityNew, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int selectedCount;
        C7234l.m30617e(tagActivityNew, "this$0");
        Objects.requireNonNull(view, "null cannot be cast to non-null type android.widget.CheckBox");
        CheckBox checkBox = (CheckBox) view;
        boolean isChecked = checkBox.isChecked();
        Object obj = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.limit.cache.bean.VideoTag");
        VideoTag videoTag = (VideoTag) obj;
        ArrayList<VideoTag> arrayList = tagActivityNew.f21776u;
        if (isChecked) {
            arrayList.add(videoTag);
        } else {
            arrayList.remove(videoTag);
        }
        if (tagActivityNew.f21776u.size() > 10) {
            tagActivityNew.f21776u.remove(videoTag);
            checkBox.setChecked(false);
            C1465z.m7463e(ApplicationC5319b.f20658h, tagActivityNew.getString(R.string.more_than_ten));
            return;
        }
        Object obj2 = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.limit.cache.bean.VideoTag");
        ((VideoTag) obj2).setSelected(isChecked);
        List data = baseQuickAdapter.getData();
        C7234l.m30616d(data, "adapter.data");
        for (Object obj3 : data) {
            if (obj3 instanceof VideoTag) {
                VideoTag videoTag2 = (VideoTag) obj3;
                if (C7234l.m30613a(videoTag2.getId(), videoTag.getId())) {
                    videoTag2.setSelected(isChecked);
                    Object obj4 = baseQuickAdapter.getData().get(baseQuickAdapter.getParentPosition(obj3));
                    Objects.requireNonNull(obj4, "null cannot be cast to non-null type com.limit.cache.bean.MoviesTag");
                    MoviesTag moviesTag = (MoviesTag) obj4;
                    if (videoTag2.isSelected()) {
                        if (!tagActivityNew.f21776u.contains(obj3)) {
                            tagActivityNew.f21776u.add(obj3);
                        }
                        selectedCount = moviesTag.getSelectedCount() + 1;
                    } else {
                        tagActivityNew.f21776u.remove(obj3);
                        selectedCount = moviesTag.getSelectedCount() - 1;
                    }
                    moviesTag.setSelectedCount(selectedCount);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (VideoTag videoTag3 : tagActivityNew.f21776u) {
            String id = videoTag3.getId();
            if (id != null) {
                hashSet.add(id);
            }
        }
        if (hashSet.size() > 0) {
            int i2 = R$id.btnCommit;
            ((Button) tagActivityNew.findViewById(i2)).setText("确认(" + hashSet.size() + ')');
            ((Button) tagActivityNew.findViewById(i2)).setClickable(true);
        } else {
            int i3 = R$id.btnCommit;
            ((Button) tagActivityNew.findViewById(i3)).setText("确认");
            ((Button) tagActivityNew.findViewById(i3)).setClickable(false);
        }
        ExpandableItemAdapter expandableItemAdapter = tagActivityNew.f21777v;
        if (expandableItemAdapter == null) {
            C7234l.m30629q("eAdapter");
            throw null;
        }
        expandableItemAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public static final void m25740L0(TagActivityNew tagActivityNew, View view) {
        C7234l.m30617e(tagActivityNew, "this$0");
        tagActivityNew.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m25741M0(TagActivityNew tagActivityNew, View view) {
        C7234l.m30617e(tagActivityNew, "this$0");
        tagActivityNew.m25747S0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public static final void m25742N0(TagActivityNew tagActivityNew, View view) {
        C7234l.m30617e(tagActivityNew, "this$0");
        tagActivityNew.f21776u.clear();
        int i = R$id.btnCommit;
        ((Button) tagActivityNew.findViewById(i)).setText("确认");
        ((Button) tagActivityNew.findViewById(i)).setClickable(false);
        ExpandableItemAdapter expandableItemAdapter = tagActivityNew.f21777v;
        if (expandableItemAdapter == null) {
            C7234l.m30629q("eAdapter");
            throw null;
        } else if (expandableItemAdapter == null) {
            C7234l.m30629q("eAdapter");
            throw null;
        } else {
            Collection<MultiItemEntity> data = expandableItemAdapter.getData();
            C7234l.m30616d(data, "eAdapter.data");
            for (MultiItemEntity multiItemEntity : data) {
                if (multiItemEntity instanceof VideoTag) {
                    ((VideoTag) multiItemEntity).setSelected(false);
                }
                if (multiItemEntity instanceof MoviesTag) {
                    ((MoviesTag) multiItemEntity).setSelectedCount(0);
                }
            }
            ExpandableItemAdapter expandableItemAdapter2 = tagActivityNew.f21777v;
            if (expandableItemAdapter2 == null) {
                C7234l.m30629q("eAdapter");
                throw null;
            }
            expandableItemAdapter2.notifyDataSetChanged();
        }
    }

    /* renamed from: S0 */
    private final void m25747S0() {
        String m30499A;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator<VideoTag> it = this.f21776u.iterator();
        while (it.hasNext()) {
            VideoTag next = it.next();
            String id = next.getId();
            if (id != null) {
                linkedHashSet.add(id);
            }
            String title = next.getTitle();
            if (title != null) {
                linkedHashSet2.add(title);
            }
        }
        Intent intent = new Intent();
        int size = linkedHashSet.size();
        String str = (String) C7141j.m30477v(linkedHashSet2);
        if (size > 0) {
            str = C7234l.m30623k(str, " 等标签");
        }
        intent.putExtra("title", str);
        m30499A = C7151t.m30499A(linkedHashSet, ",", null, null, 0, null, null, 62, null);
        intent.putExtra("ids", m30499A);
        intent.setClass(this, TagResultActivity.class);
        startActivity(intent);
    }

    /* renamed from: I0 */
    public final void mo21511I0(ListEntity<MoviesTag> listEntity) {
        C7234l.m30617e(listEntity, "list");
        List<MoviesTag> list = listEntity.getList();
        C7234l.m30616d(list, "list.list");
        for (MoviesTag moviesTag : list) {
            moviesTag.setItemType(0);
            for (VideoTag videoTag : moviesTag.getTag_list()) {
                videoTag.setType(1);
                moviesTag.addSubItem(videoTag);
            }
        }
        this.f21777v = new ExpandableItemAdapter(list);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 4);
        gridLayoutManager.mo3671q3(new C5804b(gridLayoutManager));
        int i = R$id.tagRv;
        ((RecyclerView) findViewById(i)).setLayoutManager(gridLayoutManager);
        ExpandableItemAdapter expandableItemAdapter = this.f21777v;
        if (expandableItemAdapter == null) {
            C7234l.m30629q("eAdapter");
            throw null;
        }
        expandableItemAdapter.bindToRecyclerView((RecyclerView) findViewById(i));
        ExpandableItemAdapter expandableItemAdapter2 = this.f21777v;
        if (expandableItemAdapter2 == null) {
            C7234l.m30629q("eAdapter");
            throw null;
        }
        expandableItemAdapter2.expandAll();
        ExpandableItemAdapter expandableItemAdapter3 = this.f21777v;
        if (expandableItemAdapter3 == null) {
            C7234l.m30629q("eAdapter");
            throw null;
        }
        expandableItemAdapter3.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.main.w0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                TagActivityNew.m25739J0(TagActivityNew.this, baseQuickAdapter, view, i2);
            }
        });
    }

    /* renamed from: K0 */
    public final void mo21512K0() {
        ((TextView) findViewById(R$id.btnFinish)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagActivityNew.m25740L0(TagActivityNew.this, view);
            }
        });
        ((Button) findViewById(R$id.btnCommit)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagActivityNew.m25741M0(TagActivityNew.this, view);
            }
        });
        ((Button) findViewById(R$id.btnReset)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagActivityNew.m25742N0(TagActivityNew.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tag);
        mo21512K0();
        C5062h.m22686q0(this).mo18453n(false).mo18432E();
        m25738H0();
    }
}
