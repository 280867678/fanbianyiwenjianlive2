package org.fourthline.cling.support.model;

import java.util.ArrayList;
import java.util.List;
import org.fourthline.cling.model.ModelUtil;

public enum TransportAction {
    Play,
    Stop,
    Pause,
    Seek,
    Next,
    Previous,
    Record;

    public static TransportAction[] valueOfCommaSeparatedList(String str) {
        str = ModelUtil.fromCommaSeparatedList(str);
        if (str == null) {
            return new TransportAction[0];
        }
        List arrayList = new ArrayList();
        for (Object obj : str) {
            for (Enum enumR : values()) {
                if (enumR.name().equals(obj)) {
                    arrayList.add(enumR);
                }
            }
        }
        return (TransportAction[]) arrayList.toArray(new TransportAction[arrayList.size()]);
    }
}
