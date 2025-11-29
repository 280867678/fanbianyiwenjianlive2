package com.lody.virtual.server.notification;

import android.app.PendingIntent;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.RemoteViews;
import android.widget.TextView;
import com.lody.virtual.helper.utils.Reflect;
import com.lody.virtual.helper.utils.VLog;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* loaded from: classes2.dex */
public class PendIntentCompat {
    public Map<Integer, PendingIntent> clickIntents;
    public RemoteViews mRemoteViews;

    /* JADX INFO: Access modifiers changed from: package-private */
    /* loaded from: classes2.dex */
    public class RectInfo {
        public int index;
        public PendingIntent mPendingIntent;
        public Rect rect;

        public RectInfo(Rect rect, PendingIntent pendingIntent, int i) {
            this.rect = rect;
            this.mPendingIntent = pendingIntent;
            this.index = i;
        }

        public String toString() {
            return "RectInfo{rect=" + this.rect + '}';
        }
    }

    public PendIntentCompat(RemoteViews remoteViews) {
        this.mRemoteViews = remoteViews;
    }

    private RectInfo findIntent(Rect rect, List<RectInfo> list) {
        int i = 0;
        RectInfo rectInfo = null;
        for (RectInfo rectInfo2 : list) {
            int overlapArea = getOverlapArea(rect, rectInfo2.rect);
            if (overlapArea > i) {
                if (overlapArea == 0) {
                    Log.w("PendingIntentCompat", "find two:" + rectInfo2.rect);
                }
                rectInfo = rectInfo2;
                i = overlapArea;
            }
        }
        return rectInfo;
    }

    private Map<Integer, PendingIntent> getClickIntents(RemoteViews remoteViews) {
        String str;
        HashMap hashMap = new HashMap();
        if (remoteViews == null) {
            return hashMap;
        }
        Object obj = null;
        try {
            obj = Reflect.m8619on(remoteViews).get("mActions");
        } catch (Exception e) {
            e.printStackTrace();
        }
        if (obj != null && (obj instanceof Collection)) {
            for (Object obj2 : (Collection) obj) {
                if (obj2 != null) {
                    try {
                        str = (String) Reflect.m8619on(obj2).call("getActionName").get();
                    } catch (Exception unused) {
                        str = obj2.getClass().getSimpleName();
                    }
                    if ("SetOnClickPendingIntent".equalsIgnoreCase(str)) {
                        hashMap.put(Integer.valueOf(((Integer) Reflect.m8619on(obj2).get("viewId")).intValue()), (PendingIntent) Reflect.m8619on(obj2).get("pendingIntent"));
                    }
                }
            }
        }
        return hashMap;
    }

    private int getOverlapArea(Rect rect, Rect rect2) {
        int i;
        int i2;
        Rect rect3 = new Rect();
        rect3.left = Math.max(rect.left, rect2.left);
        rect3.top = Math.max(rect.top, rect2.top);
        rect3.right = Math.min(rect.right, rect2.right);
        rect3.bottom = Math.min(rect.bottom, rect2.bottom);
        int i3 = rect3.left;
        int i4 = rect3.right;
        if (i3 >= i4 || (i = rect3.top) >= (i2 = rect3.bottom)) {
            return 0;
        }
        return (i4 - i3) * (i2 - i);
    }

    private Rect getRect(View view) {
        Rect rect = new Rect();
        rect.top = view.getTop();
        rect.left = view.getLeft();
        rect.right = view.getRight();
        rect.bottom = view.getBottom();
        ViewParent parent = view.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            Rect rect2 = getRect((ViewGroup) parent);
            rect.top += rect2.top;
            rect.left += rect2.left;
            rect.right += rect2.left;
            rect.bottom += rect2.top;
        }
        return rect;
    }

    private void setIntentByViewGroup(RemoteViews remoteViews, ViewGroup viewGroup, List<RectInfo> list) {
        RectInfo findIntent;
        int childCount = viewGroup.getChildCount();
        viewGroup.getHitRect(new Rect());
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            if (childAt instanceof ViewGroup) {
                setIntentByViewGroup(remoteViews, (ViewGroup) childAt, list);
            } else if (((childAt instanceof TextView) || (childAt instanceof ImageView)) && (findIntent = findIntent(getRect(childAt), list)) != null) {
                remoteViews.setOnClickPendingIntent(childAt.getId(), findIntent.mPendingIntent);
            }
        }
    }

    public int findPendIntents() {
        if (this.clickIntents == null) {
            this.clickIntents = getClickIntents(this.mRemoteViews);
        }
        return this.clickIntents.size();
    }

    public void setPendIntent(RemoteViews remoteViews, View view, View view2) {
        if (findPendIntents() > 0) {
            ArrayList arrayList = new ArrayList();
            VLog.m8610v(NotificationCompat.TAG, "start find intent", new Object[0]);
            int i = 0;
            for (Map.Entry<Integer, PendingIntent> entry : this.clickIntents.entrySet()) {
                View findViewById = view2.findViewById(entry.getKey().intValue());
                if (findViewById != null) {
                    arrayList.add(new RectInfo(getRect(findViewById), entry.getValue(), i));
                    i++;
                }
            }
            String str = NotificationCompat.TAG;
            VLog.m8610v(str, "find:" + arrayList, new Object[0]);
            if (view instanceof ViewGroup) {
                setIntentByViewGroup(remoteViews, (ViewGroup) view, arrayList);
            }
        }
    }
}
