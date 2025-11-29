package com.tencent.qcloud.tim.uikit.modules.contact;

import android.net.Uri;
import android.support.p036v7.widget.RecyclerView;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.imsdk.TIMFriendshipManager;
import com.tencent.imsdk.TIMValueCallBack;
import com.tencent.imsdk.friendship.TIMFriendPendencyRequest;
import com.tencent.imsdk.friendship.TIMFriendPendencyResponse;
import com.tencent.qcloud.tim.uikit.C4267R;
import com.tencent.qcloud.tim.uikit.TUIKit;
import com.tencent.qcloud.tim.uikit.component.picture.imageEngine.impl.GlideEngine;
import com.tencent.qcloud.tim.uikit.modules.contact.ContactListView;
import com.tencent.qcloud.tim.uikit.utils.ToastUtil;
import java.util.List;

/* loaded from: classes.dex */
public class ContactAdapter extends RecyclerView.AbstractC0647a<ViewHolder> {
    private boolean isSingleSelectMode;
    protected List<ContactItemBean> mData;
    protected LayoutInflater mInflater = LayoutInflater.from(TUIKit.getAppContext());
    private ContactListView.OnItemClickListener mOnClickListener;
    private ContactListView.OnSelectChangedListener mOnSelectChangedListener;
    private int mPreSelectedPosition;

    public ContactAdapter(List<ContactItemBean> list) {
        this.mData = list;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) {
        return new ViewHolder(this.mInflater.inflate(C4267R.C4270layout.contact_selecable_adapter_item, viewGroup, false));
    }

    public void onBindViewHolder(final ViewHolder viewHolder, final int i) {
        final ContactItemBean contactItemBean = this.mData.get(i);
        RelativeLayout.LayoutParams layoutParams = (RelativeLayout.LayoutParams) viewHolder.line.getLayoutParams();
        if (i >= this.mData.size() - 1) {
            layoutParams.leftMargin = 0;
        } else if (TextUtils.equals(contactItemBean.getSuspensionTag(), this.mData.get(i + 1).getSuspensionTag())) {
            layoutParams.leftMargin = viewHolder.tvName.getLeft();
        } else {
            layoutParams.leftMargin = 0;
        }
        viewHolder.line.setLayoutParams(layoutParams);
        if (!TextUtils.isEmpty(contactItemBean.getRemark())) {
            viewHolder.tvName.setText(contactItemBean.getRemark());
        } else if (!TextUtils.isEmpty(contactItemBean.getNickname())) {
            viewHolder.tvName.setText(contactItemBean.getNickname());
        } else {
            viewHolder.tvName.setText(contactItemBean.getId());
        }
        if (this.mOnSelectChangedListener != null) {
            viewHolder.ccSelect.setVisibility(0);
            viewHolder.ccSelect.setChecked(contactItemBean.isSelected());
            viewHolder.ccSelect.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.tencent.qcloud.tim.uikit.modules.contact.ContactAdapter.1
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    ContactAdapter.this.mOnSelectChangedListener.onSelectChanged(ContactAdapter.this.getItem(i), z);
                }
            });
        }
        viewHolder.content.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.qcloud.tim.uikit.modules.contact.ContactAdapter.2
            @Override // android.view.View.OnClickListener
            public void onClick(View view) {
                if (contactItemBean.isEnable()) {
                    viewHolder.ccSelect.setChecked(!viewHolder.ccSelect.isChecked());
                    contactItemBean.setSelected(viewHolder.ccSelect.isChecked());
                    if (ContactAdapter.this.mOnClickListener != null) {
                        ContactAdapter.this.mOnClickListener.onItemClick(i, contactItemBean);
                    }
                    if (ContactAdapter.this.isSingleSelectMode && i != ContactAdapter.this.mPreSelectedPosition && contactItemBean.isSelected()) {
                        ContactAdapter.this.mData.get(ContactAdapter.this.mPreSelectedPosition).setSelected(false);
                        ContactAdapter contactAdapter = ContactAdapter.this;
                        contactAdapter.notifyItemChanged(contactAdapter.mPreSelectedPosition);
                    }
                    ContactAdapter.this.mPreSelectedPosition = i;
                }
            }
        });
        viewHolder.unreadText.setVisibility(8);
        if (TextUtils.equals(TUIKit.getAppContext().getResources().getString(C4267R.string.new_friend), contactItemBean.getId())) {
            viewHolder.avatar.setImageResource(C4267R.C4268drawable.group_new_friend);
            TIMFriendPendencyRequest tIMFriendPendencyRequest = new TIMFriendPendencyRequest();
            tIMFriendPendencyRequest.setTimPendencyGetType(1);
            TIMFriendshipManager.getInstance().getPendencyList(tIMFriendPendencyRequest, new TIMValueCallBack<TIMFriendPendencyResponse>() { // from class: com.tencent.qcloud.tim.uikit.modules.contact.ContactAdapter.3
                @Override // com.tencent.imsdk.TIMValueCallBack
                public void onError(int i2, String str) {
                    ToastUtil.toastShortMessage("Error code = " + i2 + ", desc = " + str);
                }

                public void onSuccess(TIMFriendPendencyResponse tIMFriendPendencyResponse) {
                    if (tIMFriendPendencyResponse.getItems() != null) {
                        int size = tIMFriendPendencyResponse.getItems().size();
                        if (size == 0) {
                            viewHolder.unreadText.setVisibility(8);
                            return;
                        }
                        viewHolder.unreadText.setVisibility(0);
                        TextView textView = viewHolder.unreadText;
                        textView.setText("" + size);
                    }
                }
            });
        } else if (TextUtils.equals(TUIKit.getAppContext().getResources().getString(C4267R.string.group), contactItemBean.getId())) {
            viewHolder.avatar.setImageResource(C4267R.C4268drawable.group_common_list);
        } else if (TextUtils.equals(TUIKit.getAppContext().getResources().getString(C4267R.string.blacklist), contactItemBean.getId())) {
            viewHolder.avatar.setImageResource(C4267R.C4268drawable.group_black_list);
        } else if (!TextUtils.isEmpty(contactItemBean.getAvatarurl())) {
            GlideEngine.loadImage(viewHolder.avatar, Uri.parse(contactItemBean.getAvatarurl()));
        } else if (contactItemBean.isGroup()) {
            viewHolder.avatar.setImageResource(C4267R.C4268drawable.default_head);
        } else {
            viewHolder.avatar.setImageResource(C4267R.C4268drawable.default_head);
        }
    }

    public void onViewRecycled(ViewHolder viewHolder) {
        if (viewHolder != null) {
            GlideEngine.clear(viewHolder.avatar);
            viewHolder.avatar.setImageResource(0);
        }
        super.onViewRecycled((ContactAdapter) viewHolder);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public ContactItemBean getItem(int i) {
        if (i < this.mData.size()) {
            return this.mData.get(i);
        }
        return null;
    }

    @Override // android.support.p036v7.widget.RecyclerView.AbstractC0647a
    public int getItemCount() {
        List<ContactItemBean> list = this.mData;
        if (list != null) {
            return list.size();
        }
        return 0;
    }

    public void setDataSource(List<ContactItemBean> list) {
        this.mData = list;
        notifyDataSetChanged();
    }

    public void setSingleSelectMode(boolean z) {
        this.isSingleSelectMode = z;
    }

    public void setOnSelectChangedListener(ContactListView.OnSelectChangedListener onSelectChangedListener) {
        this.mOnSelectChangedListener = onSelectChangedListener;
    }

    public void setOnItemClickListener(ContactListView.OnItemClickListener onItemClickListener) {
        this.mOnClickListener = onItemClickListener;
    }

    /* loaded from: classes.dex */
    public static class ViewHolder extends RecyclerView.AbstractC0681x {
        ImageView avatar;
        CheckBox ccSelect;
        View content;
        View line;
        TextView tvName;
        TextView unreadText;

        public ViewHolder(View view) {
            super(view);
            this.tvName = (TextView) view.findViewById(C4267R.C4269id.tvCity);
            this.unreadText = (TextView) view.findViewById(C4267R.C4269id.conversation_unread);
            this.unreadText.setVisibility(8);
            this.avatar = (ImageView) view.findViewById(C4267R.C4269id.ivAvatar);
            this.ccSelect = (CheckBox) view.findViewById(C4267R.C4269id.contact_check_box);
            this.content = view.findViewById(C4267R.C4269id.selectable_contact_item);
            this.line = view.findViewById(C4267R.C4269id.view_line);
        }
    }
}
