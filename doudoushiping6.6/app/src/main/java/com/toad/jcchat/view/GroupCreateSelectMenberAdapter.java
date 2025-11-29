package com.toad.jcchat.view;

import android.content.Context;
import android.support.p022v7.widget.RecyclerView;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import co.tinode.tinodesdk.Cache;
import co.tinode.tinodesdk.JCCoreHttpInterface;
import co.tinode.tinodesdk.PinyinUtil;
import co.tinode.tinodesdk.Tinode;
import co.tinode.tinodesdk.model.JCCoreUserData;
import com.toad.jcchat.C13465R;
import com.toad.jcchat.C13472a;
import com.tomatolive.library.utils.ConstantUtils;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import p477jc.glide.Glide;
import p477jc.glide.request.RequestOptions;
import p477jc.slidebar.SlideBar;

/* loaded from: classes5.dex */
public class GroupCreateSelectMenberAdapter extends RecyclerView.Adapter {

    /* renamed from: a */
    Context f47835a;

    /* renamed from: c */
    AbstractC13951f f47837c;

    /* renamed from: d */
    AbstractC13771b f47838d;

    /* renamed from: e */
    SlideBar f47839e;

    /* renamed from: f */
    Map<String, Integer> f47840f;

    /* renamed from: g */
    private LayoutInflater f47841g;

    /* renamed from: h */
    private List<JCCoreUserData> f47842h = new ArrayList();

    /* renamed from: b */
    Map<Long, Boolean> f47836b = new HashMap();

    /* renamed from: com.toad.jcchat.view.GroupCreateSelectMenberAdapter$a */
    /* loaded from: classes5.dex */
    class C13769a extends RecyclerView.ViewHolder {

        /* renamed from: a */
        TextView f47847a;

        /* renamed from: b */
        TextView f47848b;

        /* renamed from: c */
        TextView f47849c;

        /* renamed from: d */
        TextView f47850d;

        /* renamed from: e */
        TextView f47851e;

        /* renamed from: f */
        ImageView f47852f;

        /* renamed from: g */
        ImageView f47853g;

        /* renamed from: h */
        RelativeLayout f47854h;

        /* renamed from: i */
        CheckBox f47855i;

        public C13769a(View view) {
            super(view);
            this.f47850d = (TextView) view.findViewById(C13465R.C13468id.tv_cat);
            this.f47851e = (TextView) view.findViewById(C13465R.C13468id.tv_index);
            this.f47847a = (TextView) view.findViewById(C13465R.C13468id.tv_title);
            this.f47848b = (TextView) view.findViewById(C13465R.C13468id.tv_line);
            this.f47849c = (TextView) view.findViewById(C13465R.C13468id.tv_chat);
            this.f47852f = (ImageView) view.findViewById(C13465R.C13468id.iv_logo);
            this.f47853g = (ImageView) view.findViewById(C13465R.C13468id.iv_online);
            this.f47855i = (CheckBox) view.findViewById(C13465R.C13468id.checkBox);
            RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(C13465R.C13468id.layout_tem);
            this.f47854h = relativeLayout;
            relativeLayout.setOnClickListener(new View.OnClickListener() { // from class: com.toad.jcchat.view.GroupCreateSelectMenberAdapter.a.1
                @Override // android.view.View.OnClickListener
                public void onClick(View view2) {
                    C13769a aVar = C13769a.this;
                    JCCoreUserData a = GroupCreateSelectMenberAdapter.this.m25731a(aVar.getLayoutPosition());
                    if (a != null && a.getAllowGroup() == 1) {
                        Boolean bool = GroupCreateSelectMenberAdapter.this.f47836b.get(Long.valueOf(a.getId()));
                        if (bool == null || !bool.booleanValue()) {
                            GroupCreateSelectMenberAdapter.this.f47836b.put(Long.valueOf(a.getId()), Boolean.TRUE);
                        } else {
                            GroupCreateSelectMenberAdapter.this.f47836b.remove(Long.valueOf(a.getId()));
                        }
                        C13769a aVar2 = C13769a.this;
                        AbstractC13771b bVar = GroupCreateSelectMenberAdapter.this.f47838d;
                        if (bVar != null) {
                            bVar.m25722a(aVar2.getLayoutPosition());
                        }
                        GroupCreateSelectMenberAdapter.this.f47837c.mo25601a();
                        GroupCreateSelectMenberAdapter.this.notifyDataSetChanged();
                    }
                }
            });
        }
    }

    /* renamed from: com.toad.jcchat.view.GroupCreateSelectMenberAdapter$b */
    /* loaded from: classes5.dex */
    public interface AbstractC13771b {
        /* renamed from: a */
        void m25722a(int i);
    }

    public GroupCreateSelectMenberAdapter(Context context, SlideBar slideBar, AbstractC13951f fVar) {
        this.f47835a = context;
        this.f47839e = slideBar;
        this.f47837c = fVar;
        this.f47841g = LayoutInflater.from(context);
    }

    /* renamed from: a */
    public int m25732a() {
        Map<Long, Boolean> map = this.f47836b;
        if (map == null) {
            return 0;
        }
        return map.size();
    }

    /* renamed from: a */
    public int m25730a(String str) {
        if (this.f47840f.containsKey(str)) {
            return this.f47840f.get(str).intValue();
        }
        return -1;
    }

    /* renamed from: a */
    public JCCoreUserData m25731a(int i) {
        if (i < 0 || i >= this.f47842h.size()) {
            return null;
        }
        return this.f47842h.get(i);
    }

    /* renamed from: a */
    public void m25729a(List<JCCoreUserData> list) {
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                JCCoreUserData jCCoreUserData = list.get(size);
                jCCoreUserData.setIndex(PinyinUtil.formatAlpha(jCCoreUserData.getNickname()));
            }
            Collections.sort(list, new Comparator<JCCoreUserData>() { // from class: com.toad.jcchat.view.GroupCreateSelectMenberAdapter.1
                /* renamed from: a */
                public int compare(JCCoreUserData jCCoreUserData2, JCCoreUserData jCCoreUserData3) {
                    return jCCoreUserData2.getIndex().compareToIgnoreCase(jCCoreUserData3.getIndex());
                }
            });
            Collections.sort(list, new Comparator<JCCoreUserData>() { // from class: com.toad.jcchat.view.GroupCreateSelectMenberAdapter.2
                /* renamed from: a */
                public int compare(JCCoreUserData jCCoreUserData2, JCCoreUserData jCCoreUserData3) {
                    if (!jCCoreUserData2.getIndex().equals("#") || jCCoreUserData3.getIndex().equals("#")) {
                        return (jCCoreUserData2.getIndex().equals("#") || !jCCoreUserData3.getIndex().equals("#")) ? 0 : -1;
                    }
                    return 1;
                }
            });
            Collections.sort(this.f47842h, new Comparator<JCCoreUserData>() { // from class: com.toad.jcchat.view.GroupCreateSelectMenberAdapter.3
                /* renamed from: a */
                public int compare(JCCoreUserData jCCoreUserData2, JCCoreUserData jCCoreUserData3) {
                    if (!jCCoreUserData2.getIndex().equals(jCCoreUserData3.getIndex())) {
                        return 0;
                    }
                    String str = Tinode.TOPIC_USR_PREFIX + jCCoreUserData2.getTinodeIdEncode();
                    String str2 = Tinode.TOPIC_USR_PREFIX + jCCoreUserData3.getTinodeIdEncode();
                    boolean isTopicOnline = Cache.getTinode().isHasTopicOnline(str) ? Cache.getTinode().isTopicOnline(str) : jCCoreUserData2.getOnlineStatus() == 1;
                    boolean isTopicOnline2 = Cache.getTinode().isHasTopicOnline(str2) ? Cache.getTinode().isTopicOnline(str2) : jCCoreUserData3.getOnlineStatus() == 1;
                    if (!isTopicOnline2 || isTopicOnline) {
                        return isTopicOnline == isTopicOnline2 ? 0 : -1;
                    }
                    return 1;
                }
            });
            for (int i = 0; i < list.size(); i++) {
                Log.e("汉语排序:", "" + list.get(i).getNickname() + ConstantUtils.PLACEHOLDER_STR_ONE + list.get(i).getIndex());
            }
            this.f47840f = new HashMap();
            for (int size2 = list.size() - 1; size2 >= 0; size2 += -1) {
                Log.e("汉语排序:", "" + list.get(size2).getNickname() + ConstantUtils.PLACEHOLDER_STR_ONE + list.get(size2).getIndex());
                this.f47840f.put(list.get(size2).getIndex(), Integer.valueOf(size2 + 2));
            }
            String[] strArr = (String[]) this.f47840f.keySet().toArray(new String[0]);
            Arrays.sort(strArr, new Comparator<String>() { // from class: com.toad.jcchat.view.GroupCreateSelectMenberAdapter.4
                /* renamed from: a */
                public int compare(String str, String str2) {
                    if (str.equals("#") && !str2.equals("#")) {
                        return 1;
                    }
                    if (str.equals("#") || !str2.equals("#")) {
                        return str.compareToIgnoreCase(str2);
                    }
                    return -1;
                }
            });
            this.f47839e.setLetters(strArr);
            this.f47842h.clear();
            this.f47842h.addAll(list);
            notifyDataSetChanged();
        }
    }

    /* renamed from: a */
    public void m25728a(Map<Long, Boolean> map) {
        if (this.f47836b != null) {
            this.f47836b = map;
            notifyDataSetChanged();
        }
    }

    /* renamed from: b */
    public ArrayList<JCCoreUserData> m25727b() {
        ArrayList<JCCoreUserData> arrayList = new ArrayList<>();
        List<JCCoreUserData> j = C13472a.m26100a().m26049j();
        for (int i = 0; i < j.size(); i++) {
            Boolean bool = this.f47836b.get(Long.valueOf(j.get(i).getId()));
            if (bool != null && bool.booleanValue()) {
                arrayList.add(j.get(i));
            }
        }
        return arrayList;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemCount() {
        List<JCCoreUserData> list = this.f47842h;
        if (list == null || list.size() < 1) {
            return 0;
        }
        return this.f47842h.size();
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        return 0;
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        TextView textView;
        String str;
        if (viewHolder instanceof C13769a) {
            C13769a aVar = (C13769a) viewHolder;
            JCCoreUserData a = m25731a(i);
            r8 = null;
            JCCoreUserData a2 = m25731a(i - 1);
            if (!(a2 instanceof JCCoreUserData)) {
            }
            if (a2 == null || !a2.getIndex().equalsIgnoreCase(a.getIndex())) {
                aVar.f47851e.setText(a.getIndex());
                aVar.f47851e.setVisibility(0);
            } else {
                aVar.f47851e.setVisibility(8);
            }
            aVar.f47847a.setText(JCCoreHttpInterface.isNull(a.getNickname()) ? a.getName() : a.getNickname());
            Tinode tinode = Cache.getTinode();
            if (tinode.isTopicOnline(Tinode.TOPIC_USR_PREFIX + a.getTinodeIdEncode())) {
                aVar.f47853g.setImageResource(C13465R.C13467drawable.jcchat_shape_icon_online);
                textView = aVar.f47848b;
                str = "在线";
            } else {
                aVar.f47853g.setImageResource(C13465R.C13467drawable.jcchat_shape_icon_offline);
                textView = aVar.f47848b;
                str = "离线";
            }
            textView.setText(str);
            if (a.getAllowGroup() == 1) {
                aVar.f47849c.setVisibility(8);
                aVar.f47855i.setVisibility(0);
                Boolean bool = this.f47836b.get(Long.valueOf(a.getId()));
                if (bool != null && bool.booleanValue()) {
                    aVar.f47855i.setChecked(true);
                    Glide.with(this.f47835a).load(a.getLogo()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(aVar.f47852f);
                }
            } else {
                aVar.f47849c.setText("不允许");
                aVar.f47849c.setVisibility(0);
                aVar.f47855i.setVisibility(8);
            }
            aVar.f47855i.setChecked(false);
            Glide.with(this.f47835a).load(a.getLogo()).apply(new RequestOptions().circleCrop().placeholder(C13465R.C13467drawable.jcchat_bg_pictureloading_big).error(C13465R.C13467drawable.jcchat_photo_right_circle)).into(aVar.f47852f);
        }
    }

    @Override // android.support.p022v7.widget.RecyclerView.Adapter
    public RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        if (i != 0) {
            return null;
        }
        return new C13769a(this.f47841g.inflate(C13465R.C13469layout.jcchat_item_groupcreate_selectmenber, viewGroup, false));
    }
}
