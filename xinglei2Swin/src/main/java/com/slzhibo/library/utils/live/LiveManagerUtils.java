package com.slzhibo.library.utils.live;

import android.text.TextUtils;
import com.slzhibo.library.model.LiveEntity;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class LiveManagerUtils {
    private String currentLiveId;
    private LiveEntity currentLiveItem;
    private List<LiveEntity> liveList;
    private Map<String, Boolean> userConsumptionMap;

    private static class SingletonHolder {
        private static final LiveManagerUtils INSTANCE = new LiveManagerUtils();

        private SingletonHolder() {
        }
    }

    private LiveManagerUtils() {
    }

    public static LiveManagerUtils getInstance() {
        return SingletonHolder.INSTANCE;
    }

    public void initCurrentLiveItemInfo(String str, LiveEntity liveEntity) {
        this.currentLiveId = str;
        this.currentLiveItem = liveEntity;
    }

    public ArrayList<LiveEntity> getLiveList() {
        List list = this.liveList;
        return list == null ? new ArrayList() : (ArrayList) list;
    }

    public void setLiveList(List<LiveEntity> list) {
        this.liveList = list;
    }

    public String getCurrentLiveId() {
        return this.currentLiveId;
    }

    public void setCurrentLiveId(String str) {
        this.currentLiveId = str;
    }

    public LiveEntity getCurrentLiveItem() {
        return this.currentLiveItem;
    }

    public int getCurrentLivePosition() {
        if (TextUtils.isEmpty(this.currentLiveId)) {
            return 0;
        }
        int i = 0;
        while (i < getLiveList().size()) {
            if (TextUtils.equals(this.currentLiveId, ((LiveEntity) getLiveList().get(i)).liveId)) {
                break;
            }
            i++;
        }
        i = 0;
        return i;
    }

    public void addUserConsumptionMap(String str, String str2, boolean z) {
        if (this.userConsumptionMap == null) {
            this.userConsumptionMap = new HashMap();
        }
        this.userConsumptionMap.put(formatUserConsumptionKey(str, str2), Boolean.valueOf(z));
    }

    public boolean isUserConsumptionFlag(java.lang.String r3, java.lang.String r4) {
        /* JADX: method processing error */
/*
Error: java.lang.NullPointerException
*/
        /*
        r2 = this;
        r0 = 0;
        r1 = r2.userConsumptionMap;	 Catch:{ Exception -> 0x0016 }
        if (r1 == 0) goto L_0x0016;	 Catch:{ Exception -> 0x0016 }
    L_0x0005:
        r1 = r2.userConsumptionMap;	 Catch:{ Exception -> 0x0016 }
        r3 = r2.formatUserConsumptionKey(r3, r4);	 Catch:{ Exception -> 0x0016 }
        r3 = r1.get(r3);	 Catch:{ Exception -> 0x0016 }
        r3 = (java.lang.Boolean) r3;	 Catch:{ Exception -> 0x0016 }
        r3 = r3.booleanValue();	 Catch:{ Exception -> 0x0016 }
        return r3;
    L_0x0016:
        return r0;
        */
        throw new UnsupportedOperationException("Method not decompiled: com.slzhibo.library.utils.live.LiveManagerUtils.isUserConsumptionFlag(java.lang.String, java.lang.String):boolean");
    }

    private String formatUserConsumptionKey(String str, String str2) {
        StringBuilder stringBuilder = new StringBuilder();
        stringBuilder.append(str);
        stringBuilder.append("_");
        stringBuilder.append(str2);
        return stringBuilder.toString();
    }
}
