package com.tencent.qcloud.tim.uikit.modules.group.member;

import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.p237e.RequestListener;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.TUIKit;
import com.tencent.qcloud.tim.uikit.component.picture.imageEngine.impl.GlideEngine;
import com.tencent.qcloud.tim.uikit.utils.BackgroundTasks;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes.dex */
public class GroupMemberDeleteAdapter extends BaseAdapter {
    private OnSelectChangedListener mSelectCallback;
    private List<GroupMemberInfo> mGroupMembers = new ArrayList();
    private List<GroupMemberInfo> mDelMembers = new ArrayList();

    /* loaded from: classes.dex */
    public interface OnSelectChangedListener {
        void onSelectChanged(List<GroupMemberInfo> list);
    }

    @Override // android.widget.Adapter
    public long getItemId(int i) {
        return 0L;
    }

    @Override // android.widget.Adapter
    public int getCount() {
        return this.mGroupMembers.size();
    }

    @Override // android.widget.Adapter
    public GroupMemberInfo getItem(int i) {
        return this.mGroupMembers.get(i);
    }

    @Override // android.widget.Adapter
    public View getView(int i, View view, ViewGroup viewGroup) {
        MyViewHolder myViewHolder;
        if (view == null) {
            view = LayoutInflater.from(TUIKit.getAppContext()).inflate(C4267R.C4270layout.group_member_del_adpater, viewGroup, false);
            myViewHolder = new MyViewHolder();
            myViewHolder.memberIcon = (ImageView) view.findViewById(C4267R.C4269id.group_member_icon);
            myViewHolder.memberName = (TextView) view.findViewById(C4267R.C4269id.group_member_name);
            myViewHolder.delCheck = (CheckBox) view.findViewById(C4267R.C4269id.group_member_del_check);
            view.setTag(myViewHolder);
        } else {
            myViewHolder = (MyViewHolder) view.getTag();
        }
        final GroupMemberInfo item = getItem(i);
        if (!TextUtils.isEmpty(item.getIconUrl())) {
            GlideEngine.loadImage(myViewHolder.memberIcon, item.getIconUrl(), (RequestListener) null);
        }
        myViewHolder.memberName.setText(item.getAccount());
        myViewHolder.delCheck.setChecked(false);
        myViewHolder.delCheck.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberDeleteAdapter.1
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                if (z) {
                    GroupMemberDeleteAdapter.this.mDelMembers.add(item);
                } else {
                    GroupMemberDeleteAdapter.this.mDelMembers.remove(item);
                }
                if (GroupMemberDeleteAdapter.this.mSelectCallback != null) {
                    GroupMemberDeleteAdapter.this.mSelectCallback.onSelectChanged(GroupMemberDeleteAdapter.this.mDelMembers);
                }
            }
        });
        return view;
    }

    public void setDataSource(List<GroupMemberInfo> list) {
        if (list != null) {
            this.mGroupMembers = list;
            BackgroundTasks.getInstance().runOnUiThread(new Runnable() { // from class: com.tencent.qcloud.tim.uikit.modules.group.member.GroupMemberDeleteAdapter.2
                @Override // java.lang.Runnable
                public void run() {
                    GroupMemberDeleteAdapter.this.notifyDataSetChanged();
                }
            });
        }
    }

    public void setOnSelectChangedListener(OnSelectChangedListener onSelectChangedListener) {
        this.mSelectCallback = onSelectChangedListener;
    }

    public void clear() {
        this.mDelMembers.clear();
    }

    /* loaded from: classes.dex */
    private class MyViewHolder {
        private CheckBox delCheck;
        private ImageView memberIcon;
        private TextView memberName;

        private MyViewHolder() {
        }
    }
}
