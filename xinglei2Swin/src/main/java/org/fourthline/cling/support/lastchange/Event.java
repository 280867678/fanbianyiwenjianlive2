package org.fourthline.cling.support.lastchange;

import java.util.ArrayList;
import java.util.List;
import org.fourthline.cling.model.types.UnsignedIntegerFourBytes;

public class Event {
    protected List<InstanceID> instanceIDs = new ArrayList();

    public Event(List<InstanceID> list) {
        this.instanceIDs = list;
    }

    public List<InstanceID> getInstanceIDs() {
        return this.instanceIDs;
    }

    public InstanceID getInstanceID(UnsignedIntegerFourBytes unsignedIntegerFourBytes) {
        for (InstanceID instanceID : this.instanceIDs) {
            if (instanceID.getId().equals(unsignedIntegerFourBytes)) {
                return instanceID;
            }
        }
        return null;
    }

    public void clear() {
        this.instanceIDs = new ArrayList();
    }

    public void setEventedValue(UnsignedIntegerFourBytes unsignedIntegerFourBytes, EventedValue eventedValue) {
        InstanceID instanceID = null;
        for (InstanceID instanceID2 : getInstanceIDs()) {
            if (instanceID2.getId().equals(unsignedIntegerFourBytes)) {
                instanceID = instanceID2;
            }
        }
        if (instanceID == null) {
            instanceID = new InstanceID(unsignedIntegerFourBytes);
            getInstanceIDs().add(instanceID);
        }
        unsignedIntegerFourBytes = instanceID.getValues().iterator();
        while (unsignedIntegerFourBytes.hasNext()) {
            if (((EventedValue) unsignedIntegerFourBytes.next()).getClass().equals(eventedValue.getClass())) {
                unsignedIntegerFourBytes.remove();
            }
        }
        instanceID.getValues().add(eventedValue);
    }

    public <EV extends EventedValue> EV getEventedValue(UnsignedIntegerFourBytes unsignedIntegerFourBytes, Class<EV> cls) {
        for (InstanceID instanceID : getInstanceIDs()) {
            if (instanceID.getId().equals(unsignedIntegerFourBytes)) {
                for (EventedValue eventedValue : instanceID.getValues()) {
                    if (eventedValue.getClass().equals(cls)) {
                        return eventedValue;
                    }
                }
                continue;
            }
        }
        return null;
    }

    public boolean hasChanges() {
        for (InstanceID values : this.instanceIDs) {
            if (values.getValues().size() > 0) {
                return true;
            }
        }
        return false;
    }
}
