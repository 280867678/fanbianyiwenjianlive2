package com.slzhibo.library.ui.view.widget.matisse.internal.model;

import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item;
import com.slzhibo.library.ui.view.widget.matisse.internal.entity.SelectionSpec;
import com.slzhibo.library.ui.view.widget.matisse.internal.utils.PathUtils;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;

public class SelectedItemCollection {
    public static final int COLLECTION_IMAGE = 1;
    public static final int COLLECTION_MIXED = 3;
    public static final int COLLECTION_UNDEFINED = 0;
    public static final int COLLECTION_VIDEO = 2;
    public static final String STATE_COLLECTION_TYPE = "state_collection_type";
    public static final String STATE_SELECTION = "state_selection";
    private int mCollectionType = 0;
    private final Context mContext;
    private Set<Item> mItems;

    public SelectedItemCollection(Context context) {
        this.mContext = context;
    }

    public void onCreate(Bundle bundle) {
        if (bundle == null) {
            this.mItems = new LinkedHashSet();
            return;
        }
        this.mItems = new LinkedHashSet(bundle.getParcelableArrayList("state_selection"));
        this.mCollectionType = bundle.getInt("state_collection_type", 0);
    }

    public void setDefaultSelection(List<Item> list) {
        this.mItems.addAll(list);
    }

    public void onSaveInstanceState(Bundle bundle) {
        bundle.putParcelableArrayList("state_selection", new ArrayList(this.mItems));
        bundle.putInt("state_collection_type", this.mCollectionType);
    }

    public Bundle getDataWithBundle() {
        Bundle bundle = new Bundle();
        bundle.putParcelableArrayList("state_selection", new ArrayList(this.mItems));
        bundle.putInt("state_collection_type", this.mCollectionType);
        return bundle;
    }

    public boolean add(Item item) {
        if (typeConflict(item)) {
            throw new IllegalArgumentException("Can't select images and videos at the same time.");
        }
        boolean add = this.mItems.add(item);
        if (add) {
            int i = this.mCollectionType;
            if (i == 0) {
                if (item.isImage()) {
                    this.mCollectionType = 1;
                } else if (item.isVideo() != null) {
                    this.mCollectionType = 2;
                }
            } else if (i == 1) {
                if (item.isVideo() != null) {
                    this.mCollectionType = 3;
                }
            } else if (i == 2 && item.isImage() != null) {
                this.mCollectionType = 3;
            }
        }
        return add;
    }

    public boolean remove(Item item) {
        item = this.mItems.remove(item);
        if (item != null) {
            if (this.mItems.size() == 0) {
                this.mCollectionType = 0;
            } else if (this.mCollectionType == 3) {
                refineCollectionType();
            }
        }
        return item;
    }

    public void overwrite(ArrayList<Item> arrayList, int i) {
        if (arrayList.size() == 0) {
            this.mCollectionType = 0;
        } else {
            this.mCollectionType = i;
        }
        this.mItems.clear();
        this.mItems.addAll(arrayList);
    }

    public List<Item> asList() {
        return new ArrayList(this.mItems);
    }

    public List<Uri> asListOfUri() {
        List<Uri> arrayList = new ArrayList();
        for (Item contentUri : this.mItems) {
            arrayList.add(contentUri.getContentUri());
        }
        return arrayList;
    }

    public List<String> asListOfString() {
        List<String> arrayList = new ArrayList();
        for (Item contentUri : this.mItems) {
            arrayList.add(PathUtils.getPath(this.mContext, contentUri.getContentUri()));
        }
        return arrayList;
    }

    public boolean isEmpty() {
        Set set = this.mItems;
        if (set != null) {
            if (!set.isEmpty()) {
                return false;
            }
        }
        return true;
    }

    public boolean isSelected(Item item) {
        return this.mItems.contains(item);
    }

    public com.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause isAcceptable(com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item r7) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r6 = this;
        r0 = r6.maxSelectableReached();
        if (r0 == 0) goto L_0x0044;
    L_0x0006:
        r7 = r6.currentMaxSelectable();
        r0 = 0;
        r1 = 1;
        r2 = r6.mContext;	 Catch:{ NotFoundException -> 0x002e, NoClassDefFoundError -> 0x001d }
        r3 = com.slzhibo.library.R.string.fq_matisse_error_over_count;	 Catch:{ NotFoundException -> 0x002e, NoClassDefFoundError -> 0x001d }
        r4 = new java.lang.Object[r1];	 Catch:{ NotFoundException -> 0x002e, NoClassDefFoundError -> 0x001d }
        r5 = java.lang.Integer.valueOf(r7);	 Catch:{ NotFoundException -> 0x002e, NoClassDefFoundError -> 0x001d }
        r4[r0] = r5;	 Catch:{ NotFoundException -> 0x002e, NoClassDefFoundError -> 0x001d }
        r7 = r2.getString(r3, r4);	 Catch:{ NotFoundException -> 0x002e, NoClassDefFoundError -> 0x001d }
        goto L_0x003e;
    L_0x001d:
        r2 = r6.mContext;
        r3 = com.slzhibo.library.R.string.fq_matisse_error_over_count;
        r1 = new java.lang.Object[r1];
        r7 = java.lang.Integer.valueOf(r7);
        r1[r0] = r7;
        r7 = r2.getString(r3, r1);
        goto L_0x003e;
    L_0x002e:
        r2 = r6.mContext;
        r3 = com.slzhibo.library.R.string.fq_matisse_error_over_count;
        r1 = new java.lang.Object[r1];
        r7 = java.lang.Integer.valueOf(r7);
        r1[r0] = r7;
        r7 = r2.getString(r3, r1);
    L_0x003e:
        r0 = new com.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause;
        r0.<init>(r7);
        return r0;
    L_0x0044:
        r0 = r6.typeConflict(r7);
        if (r0 == 0) goto L_0x0058;
    L_0x004a:
        r7 = new com.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause;
        r0 = r6.mContext;
        r1 = com.slzhibo.library.R.string.fq_matisse_error_type_conflict;
        r0 = r0.getString(r1);
        r7.<init>(r0);
        return r7;
    L_0x0058:
        r0 = r6.mContext;
        r7 = com.slzhibo.library.ui.view.widget.matisse.internal.utils.PhotoMetadataUtils.isAcceptable(r0, r7);
        return r7;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.ui.view.widget.matisse.internal.model.SelectedItemCollection.isAcceptable(com.slzhibo.library.ui.view.widget.matisse.internal.entity.Item):com.slzhibo.library.ui.view.widget.matisse.internal.entity.IncapableCause");
    }

    public boolean maxSelectableReached() {
        return this.mItems.size() == currentMaxSelectable();
    }

    private int currentMaxSelectable() {
        SelectionSpec instance = SelectionSpec.getInstance();
        int i = instance.maxSelectable;
        if (i > 0) {
            return i;
        }
        int i2 = this.mCollectionType;
        if (i2 == 1) {
            return instance.maxImageSelectable;
        }
        return i2 == 2 ? instance.maxVideoSelectable : i;
    }

    public int getCollectionType() {
        return this.mCollectionType;
    }

    private void refineCollectionType() {
        Object obj = null;
        Object obj2 = null;
        for (Item item : this.mItems) {
            if (item.isImage() && obj == null) {
                obj = 1;
            }
            if (item.isVideo() && obj2 == null) {
                obj2 = 1;
            }
        }
        if (obj != null && obj2 != null) {
            this.mCollectionType = 3;
        } else if (obj != null) {
            this.mCollectionType = 1;
        } else if (obj2 != null) {
            this.mCollectionType = 2;
        }
    }

    public boolean typeConflict(Item item) {
        if (SelectionSpec.getInstance().mediaTypeExclusive) {
            if (item.isImage()) {
                int i = this.mCollectionType;
                if (i == 2 || i == 3) {
                    return true;
                }
            }
            if (item.isVideo() != null) {
                item = this.mCollectionType;
                if (item == 1) {
                    return true;
                }
                if (item == 3) {
                    return true;
                }
            }
        }
        return false;
    }

    public int count() {
        return this.mItems.size();
    }

    public int checkedNumOf(Item item) {
        item = new ArrayList(this.mItems).indexOf(item);
        return item == -1 ? Integer.MIN_VALUE : item + 1;
    }
}
