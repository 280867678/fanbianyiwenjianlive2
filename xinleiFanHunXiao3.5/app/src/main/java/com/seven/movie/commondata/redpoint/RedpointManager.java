package com.seven.movie.commondata.redpoint;

import com.seven.movie.common.utils.IOUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* loaded from: classes10.dex */
public class RedpointManager {
    private static HashMap<Integer, RedPointGroup> redPointGroups = new HashMap<>();
    private static HashMap<RedPointParent, RedPoint> redPointRecord = new HashMap<>();

    /* loaded from: classes10.dex */
    public interface RedPointParent {
        void hindPoint();

        void showPoint();
    }

    public static void register(RedPointParent redPointParent, int i) {
        RedPointGroup redPointGroup;
        if (redPointGroups.containsKey(Integer.valueOf(i))) {
            redPointGroup = redPointGroups.get(Integer.valueOf(i));
        } else {
            redPointGroup = new RedPointGroup();
        }
        RedPoint redPointWrapper = redPointWrapper(redPointParent);
        redPointWrapper.addGroup(redPointGroup);
        redPointGroup.add(redPointWrapper);
        redPointGroups.put(Integer.valueOf(i), redPointGroup);
    }

    private static RedPoint redPointWrapper(RedPointParent redPointParent) {
        if (redPointRecord.containsKey(redPointParent)) {
            return redPointRecord.get(redPointParent);
        }
        RedPoint redPoint = new RedPoint(redPointParent);
        redPointRecord.put(redPointParent, redPoint);
        return redPoint;
    }

    public static void notifyGroup(int i) {
        if (redPointGroups.containsKey(Integer.valueOf(i))) {
            redPointGroups.get(Integer.valueOf(i)).show();
            return;
        }
        redPointGroups.put(Integer.valueOf(i), new RedPointGroup());
    }

    public static void cancelGroup(int i) {
        if (redPointGroups.containsKey(Integer.valueOf(i))) {
            redPointGroups.get(Integer.valueOf(i)).cancel();
            return;
        }
        redPointGroups.put(Integer.valueOf(i), new RedPointGroup());
    }

    public static HashMap<RedPointParent, RedPoint> getRedpoints() {
        return redPointRecord;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes10.dex */
    public static class RedPoint {
        private ArrayList<RedPointGroup> groups = new ArrayList<>();
        private RedPointParent mRedPointParent;
        private boolean statusIsShow;

        public RedPoint(RedPointParent redPointParent) {
            this.mRedPointParent = redPointParent;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public void addGroup(RedPointGroup redPointGroup) {
            if (!this.groups.contains(redPointGroup)) {
                this.groups.add(redPointGroup);
            }
        }

        void show() {
            this.statusIsShow = true;
            this.mRedPointParent.showPoint();
        }

        void hind() {
            Iterator<RedPointGroup> it2 = this.groups.iterator();
            while (it2.hasNext()) {
                if (it2.next().statusIsShow) {
                    return;
                }
            }
            this.mRedPointParent.hindPoint();
            this.statusIsShow = false;
        }

        public String toString() {
            return "Badge " + this.statusIsShow;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* loaded from: classes10.dex */
    public static class RedPointGroup {
        private ArrayList<RedPoint> redPoints;
        public boolean statusIsShow;

        private RedPointGroup() {
            this.redPoints = new ArrayList<>();
        }

        public void add(RedPoint redPoint) {
            if (!this.redPoints.contains(redPoint)) {
                this.redPoints.add(redPoint);
            }
            if (this.statusIsShow) {
                show();
            } else {
                cancel();
            }
        }

        public void show() {
            this.statusIsShow = true;
            Iterator<RedPoint> it2 = this.redPoints.iterator();
            while (it2.hasNext()) {
                it2.next().show();
            }
        }

        public void cancel() {
            this.statusIsShow = false;
            Iterator<RedPoint> it2 = this.redPoints.iterator();
            while (it2.hasNext()) {
                it2.next().hind();
            }
        }

        public String toString() {
            return "RedGroup " + this.statusIsShow + IOUtils.LINE_SEPARATOR_UNIX + this.redPoints.toString() + IOUtils.LINE_SEPARATOR_UNIX;
        }
    }
}
