package org.fourthline.cling.support.model;

import java.util.ArrayList;
import org.fourthline.cling.model.ModelUtil;
import org.fourthline.cling.model.types.InvalidValueException;

public class ProtocolInfos extends ArrayList<ProtocolInfo> {
    public ProtocolInfos(ProtocolInfo... protocolInfoArr) {
        for (Object add : protocolInfoArr) {
            add(add);
        }
    }

    public ProtocolInfos(String str) throws InvalidValueException {
        str = ModelUtil.fromCommaSeparatedList(str);
        if (str != null) {
            for (String protocolInfo : str) {
                add(new ProtocolInfo(protocolInfo));
            }
        }
    }

    public String toString() {
        return ModelUtil.toCommaSeparatedList(toArray(new ProtocolInfo[size()]));
    }
}
