package com.limit.cache.p342ui.page.main;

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
import com.gyf.immersionbar.C5087h;
import com.limit.cache.ApplicationC5344b;
import com.limit.cache.R$id;
import com.limit.cache.adapter.ExpandableItemAdapter;
import com.limit.cache.bean.ListEntity;
import com.limit.cache.bean.MoviesTag;
import com.limit.cache.bean.VideoTag;
import com.limit.cache.p338f.AbstractC5471c;
import com.limit.cache.p338f.C5482i;
import com.p481cw.p482x173d658.R;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Objects;
import p063c.p089d.p090a.p093l.C1477v;
import p063c.p089d.p090a.p093l.C1483z;
import p421f.p425s.C7168j;
import p421f.p425s.C7178t;
import p421f.p435x.p437c.C7261l;

/* renamed from: com.limit.cache.ui.page.main.TagActivityNew */
/* loaded from: classes.dex */
public final class TagActivityNew extends BaseActivity {

    /* renamed from: u */
    private final ArrayList<VideoTag> f23928u = new ArrayList<>();

    /* renamed from: v */
    private ExpandableItemAdapter f23929v;

    /* renamed from: com.limit.cache.ui.page.main.TagActivityNew$a */
    /* loaded from: classes.dex */
    public static final class C5829a extends AbstractC5471c<ListEntity<MoviesTag>> {
        C5829a() {
            super(TagActivityNew.this, false);
        }

        /* JADX INFO: Access modifiers changed from: protected */
        @Override // com.limit.cache.p338f.AbstractC5471c
        /* renamed from: j */
        public void mo5349h(ListEntity<MoviesTag> listEntity) {
            C7261l.m1863e(listEntity, "moviesTagListEntity");
            if (listEntity.getList() == null || listEntity.getList().size() == 0) {
                return;
            }
            TagActivityNew.this.m6012I0(listEntity);
        }
    }

    /* renamed from: com.limit.cache.ui.page.main.TagActivityNew$b */
    /* loaded from: classes.dex */
    public static final class C5830b extends GridLayoutManager.AbstractC0659c {

        /* renamed from: b */
        final /* synthetic */ GridLayoutManager f23932b;

        C5830b(GridLayoutManager gridLayoutManager) {
            this.f23932b = gridLayoutManager;
        }

        @Override // androidx.recyclerview.widget.GridLayoutManager.AbstractC0659c
        public int getSpanSize(int i) {
            ExpandableItemAdapter expandableItemAdapter = TagActivityNew.this.f23929v;
            if (expandableItemAdapter == null) {
                C7261l.m1851q("eAdapter");
                throw null;
            } else if (expandableItemAdapter.getItemViewType(i) != 1) {
                return this.f23932b.m23885h3();
            } else {
                return 1;
            }
        }
    }

    /* renamed from: H0 */
    private final void m6013H0() {
        C5482i.m7101b().m7163c().m2454k(C1477v.m20621f(this)).mo2376d(new C5829a());
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: J0 */
    public static final void m6011J0(TagActivityNew tagActivityNew, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        int selectedCount;
        C7261l.m1863e(tagActivityNew, "this$0");
        Objects.requireNonNull(view, "null cannot be cast to non-null type android.widget.CheckBox");
        CheckBox checkBox = (CheckBox) view;
        boolean isChecked = checkBox.isChecked();
        Object obj = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj, "null cannot be cast to non-null type com.limit.cache.bean.VideoTag");
        VideoTag videoTag = (VideoTag) obj;
        ArrayList<VideoTag> arrayList = tagActivityNew.f23928u;
        if (isChecked) {
            arrayList.add(videoTag);
        } else {
            arrayList.remove(videoTag);
        }
        if (tagActivityNew.f23928u.size() > 10) {
            tagActivityNew.f23928u.remove(videoTag);
            checkBox.setChecked(false);
            C1483z.m20581e(ApplicationC5344b.f22811h, tagActivityNew.getString(R.string.more_than_ten));
            return;
        }
        Object obj2 = baseQuickAdapter.getData().get(i);
        Objects.requireNonNull(obj2, "null cannot be cast to non-null type com.limit.cache.bean.VideoTag");
        ((VideoTag) obj2).setSelected(isChecked);
        List data = baseQuickAdapter.getData();
        C7261l.m1864d(data, "adapter.data");
        for (Object obj3 : data) {
            if (obj3 instanceof VideoTag) {
                VideoTag videoTag2 = (VideoTag) obj3;
                if (C7261l.m1867a(videoTag2.getId(), videoTag.getId())) {
                    videoTag2.setSelected(isChecked);
                    Object obj4 = baseQuickAdapter.getData().get(baseQuickAdapter.getParentPosition(obj3));
                    Objects.requireNonNull(obj4, "null cannot be cast to non-null type com.limit.cache.bean.MoviesTag");
                    MoviesTag moviesTag = (MoviesTag) obj4;
                    if (videoTag2.isSelected()) {
                        if (!tagActivityNew.f23928u.contains(obj3)) {
                            tagActivityNew.f23928u.add(obj3);
                        }
                        selectedCount = moviesTag.getSelectedCount() + 1;
                    } else {
                        tagActivityNew.f23928u.remove(obj3);
                        selectedCount = moviesTag.getSelectedCount() - 1;
                    }
                    moviesTag.setSelectedCount(selectedCount);
                }
            }
        }
        HashSet hashSet = new HashSet();
        for (VideoTag videoTag3 : tagActivityNew.f23928u) {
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
        ExpandableItemAdapter expandableItemAdapter = tagActivityNew.f23929v;
        if (expandableItemAdapter == null) {
            C7261l.m1851q("eAdapter");
            throw null;
        }
        expandableItemAdapter.notifyDataSetChanged();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: L0 */
    public static final void m6009L0(TagActivityNew tagActivityNew, View view) {
        C7261l.m1863e(tagActivityNew, "this$0");
        tagActivityNew.finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: M0 */
    public static final void m6008M0(TagActivityNew tagActivityNew, View view) {
        C7261l.m1863e(tagActivityNew, "this$0");
        tagActivityNew.m6002S0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: N0 */
    public static final void m6007N0(TagActivityNew tagActivityNew, View view) {
        C7261l.m1863e(tagActivityNew, "this$0");
        tagActivityNew.f23928u.clear();
        int i = R$id.btnCommit;
        ((Button) tagActivityNew.findViewById(i)).setText("确认");
        ((Button) tagActivityNew.findViewById(i)).setClickable(false);
        ExpandableItemAdapter expandableItemAdapter = tagActivityNew.f23929v;
        if (expandableItemAdapter == null) {
            C7261l.m1851q("eAdapter");
            throw null;
        } else if (expandableItemAdapter == null) {
            C7261l.m1851q("eAdapter");
            throw null;
        } else {
            Collection<MultiItemEntity> data = expandableItemAdapter.getData();
            C7261l.m1864d(data, "eAdapter.data");
            for (MultiItemEntity multiItemEntity : data) {
                if (multiItemEntity instanceof VideoTag) {
                    ((VideoTag) multiItemEntity).setSelected(false);
                }
                if (multiItemEntity instanceof MoviesTag) {
                    ((MoviesTag) multiItemEntity).setSelectedCount(0);
                }
            }
            ExpandableItemAdapter expandableItemAdapter2 = tagActivityNew.f23929v;
            if (expandableItemAdapter2 == null) {
                C7261l.m1851q("eAdapter");
                throw null;
            }
            expandableItemAdapter2.notifyDataSetChanged();
        }
    }

    /* renamed from: S0 */
    private final void m6002S0() {
        String m1967A;
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        LinkedHashSet linkedHashSet2 = new LinkedHashSet();
        Iterator<VideoTag> it = this.f23928u.iterator();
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
        String str = (String) C7168j.m1989v(linkedHashSet2);
        if (size > 0) {
            str = C7261l.m1857k(str, " 等标签");
        }
        intent.putExtra("title", str);
        m1967A = C7178t.m1967A(linkedHashSet, ",", null, null, 0, null, null, 62, null);
        intent.putExtra("ids", m1967A);
        intent.setClass(this, TagResultActivity.class);
        startActivity(intent);
    }

    /* renamed from: I0 */
    public final void m6012I0(ListEntity<MoviesTag> listEntity) {
        C7261l.m1863e(listEntity, "list");
        List<MoviesTag> list = listEntity.getList();
        C7261l.m1864d(list, "list.list");
        for (MoviesTag moviesTag : list) {
            moviesTag.setItemType(0);
            for (VideoTag videoTag : moviesTag.getTag_list()) {
                videoTag.setType(1);
                moviesTag.addSubItem(videoTag);
            }
        }
        this.f23929v = new ExpandableItemAdapter(list);
        GridLayoutManager gridLayoutManager = new GridLayoutManager(this, 4);
        gridLayoutManager.m23876q3(new C5830b(gridLayoutManager));
        int i = R$id.tagRv;
        ((RecyclerView) findViewById(i)).setLayoutManager(gridLayoutManager);
        ExpandableItemAdapter expandableItemAdapter = this.f23929v;
        if (expandableItemAdapter == null) {
            C7261l.m1851q("eAdapter");
            throw null;
        }
        expandableItemAdapter.bindToRecyclerView((RecyclerView) findViewById(i));
        ExpandableItemAdapter expandableItemAdapter2 = this.f23929v;
        if (expandableItemAdapter2 == null) {
            C7261l.m1851q("eAdapter");
            throw null;
        }
        expandableItemAdapter2.expandAll();
        ExpandableItemAdapter expandableItemAdapter3 = this.f23929v;
        if (expandableItemAdapter3 == null) {
            C7261l.m1851q("eAdapter");
            throw null;
        }
        expandableItemAdapter3.setOnItemChildClickListener(new BaseQuickAdapter.OnItemChildClickListener() { // from class: com.limit.cache.ui.page.main.w0
            @Override // com.chad.library.adapter.base.BaseQuickAdapter.OnItemChildClickListener
            public final void onItemChildClick(BaseQuickAdapter baseQuickAdapter, View view, int i2) {
                TagActivityNew.m6011J0(TagActivityNew.this, baseQuickAdapter, view, i2);
            }
        });
    }

    /* renamed from: K0 */
    public final void m6010K0() {
        ((TextView) findViewById(R$id.btnFinish)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.v0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagActivityNew.m6009L0(TagActivityNew.this, view);
            }
        });
        ((Button) findViewById(R$id.btnCommit)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.x0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagActivityNew.m6008M0(TagActivityNew.this, view);
            }
        });
        ((Button) findViewById(R$id.btnReset)).setOnClickListener(new View.OnClickListener() { // from class: com.limit.cache.ui.page.main.u0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TagActivityNew.m6007N0(TagActivityNew.this, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.trello.rxlifecycle2.components.support.RxAppCompatActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_tag);
        m6010K0();
        C5087h.m8391q0(this).m8398n(false).m8445E();
        m6013H0();
    }
}
