package org.fourthline.cling.support.igd;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.logging.Logger;
import org.fourthline.cling.model.action.ActionInvocation;
import org.fourthline.cling.model.message.UpnpResponse;
import org.fourthline.cling.model.meta.Device;
import org.fourthline.cling.model.meta.Service;
import org.fourthline.cling.model.types.DeviceType;
import org.fourthline.cling.model.types.ServiceType;
import org.fourthline.cling.model.types.UDADeviceType;
import org.fourthline.cling.model.types.UDAServiceType;
import org.fourthline.cling.registry.DefaultRegistryListener;
import org.fourthline.cling.registry.Registry;
import org.fourthline.cling.support.igd.callback.PortMappingAdd;
import org.fourthline.cling.support.igd.callback.PortMappingDelete;
import org.fourthline.cling.support.model.PortMapping;

public class PortMappingListener extends DefaultRegistryListener {
    public static final DeviceType CONNECTION_DEVICE_TYPE = new UDADeviceType("WANConnectionDevice", 1);
    public static final DeviceType IGD_DEVICE_TYPE = new UDADeviceType("InternetGatewayDevice", 1);
    public static final ServiceType IP_SERVICE_TYPE = new UDAServiceType("WANIPConnection", 1);
    public static final ServiceType PPP_SERVICE_TYPE = new UDAServiceType("WANPPPConnection", 1);
    private static final Logger log = Logger.getLogger(PortMappingListener.class.getName());
    protected Map<Service, List<PortMapping>> activePortMappings;
    protected PortMapping[] portMappings;

    public PortMappingListener(PortMapping portMapping) {
        this(new PortMapping[]{portMapping});
    }

    public PortMappingListener(PortMapping[] portMappingArr) {
        this.activePortMappings = new HashMap();
        this.portMappings = portMappingArr;
    }

    public synchronized void deviceAdded(Registry registry, Device device) {
        device = discoverConnectionService(device);
        if (device != null) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("Activating port mappings on: ");
            stringBuilder.append(device);
            logger.fine(stringBuilder.toString());
            ArrayList arrayList = new ArrayList();
            for (final PortMapping portMapping : this.portMappings) {
                final ArrayList arrayList2 = arrayList;
                new PortMappingAdd(device, registry.getUpnpService().getControlPoint(), portMapping) {
                    public void success(ActionInvocation actionInvocation) {
                        actionInvocation = PortMappingListener.log;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Port mapping added: ");
                        stringBuilder.append(portMapping);
                        actionInvocation.fine(stringBuilder.toString());
                        arrayList2.add(portMapping);
                    }

                    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
                        actionInvocation = PortMappingListener.this;
                        upnpResponse = new StringBuilder();
                        upnpResponse.append("Failed to add port mapping: ");
                        upnpResponse.append(portMapping);
                        actionInvocation.handleFailureMessage(upnpResponse.toString());
                        actionInvocation = PortMappingListener.this;
                        upnpResponse = new StringBuilder();
                        upnpResponse.append("Reason: ");
                        upnpResponse.append(str);
                        actionInvocation.handleFailureMessage(upnpResponse.toString());
                    }
                }.run();
            }
            this.activePortMappings.put(device, arrayList);
        }
    }

    public synchronized void deviceRemoved(Registry registry, Device device) {
        for (Object obj : device.findServices()) {
            Iterator it = this.activePortMappings.entrySet().iterator();
            while (it.hasNext()) {
                Entry entry = (Entry) it.next();
                if (((Service) entry.getKey()).equals(obj)) {
                    if (((List) entry.getValue()).size() > 0) {
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Device disappeared, couldn't delete port mappings: ");
                        stringBuilder.append(((List) entry.getValue()).size());
                        handleFailureMessage(stringBuilder.toString());
                    }
                    it.remove();
                }
            }
        }
    }

    public synchronized void beforeShutdown(Registry registry) {
        for (Entry entry : this.activePortMappings.entrySet()) {
            Iterator it = ((List) entry.getValue()).iterator();
            while (it.hasNext()) {
                final PortMapping portMapping = (PortMapping) it.next();
                Logger logger = log;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Trying to delete port mapping on IGD: ");
                stringBuilder.append(portMapping);
                logger.fine(stringBuilder.toString());
                final Iterator it2 = it;
                new PortMappingDelete((Service) entry.getKey(), registry.getUpnpService().getControlPoint(), portMapping) {
                    public void success(ActionInvocation actionInvocation) {
                        actionInvocation = PortMappingListener.log;
                        StringBuilder stringBuilder = new StringBuilder();
                        stringBuilder.append("Port mapping deleted: ");
                        stringBuilder.append(portMapping);
                        actionInvocation.fine(stringBuilder.toString());
                        it2.remove();
                    }

                    public void failure(ActionInvocation actionInvocation, UpnpResponse upnpResponse, String str) {
                        actionInvocation = PortMappingListener.this;
                        upnpResponse = new StringBuilder();
                        upnpResponse.append("Failed to delete port mapping: ");
                        upnpResponse.append(portMapping);
                        actionInvocation.handleFailureMessage(upnpResponse.toString());
                        actionInvocation = PortMappingListener.this;
                        upnpResponse = new StringBuilder();
                        upnpResponse.append("Reason: ");
                        upnpResponse.append(str);
                        actionInvocation.handleFailureMessage(upnpResponse.toString());
                    }
                }.run();
            }
        }
    }

    protected Service discoverConnectionService(Device device) {
        if (!device.getType().equals(IGD_DEVICE_TYPE)) {
            return null;
        }
        Device[] findDevices = device.findDevices(CONNECTION_DEVICE_TYPE);
        if (findDevices.length == 0) {
            Logger logger = log;
            StringBuilder stringBuilder = new StringBuilder();
            stringBuilder.append("IGD doesn't support '");
            stringBuilder.append(CONNECTION_DEVICE_TYPE);
            stringBuilder.append("': ");
            stringBuilder.append(device);
            logger.fine(stringBuilder.toString());
            return null;
        }
        Device device2 = findDevices[0];
        Logger logger2 = log;
        stringBuilder = new StringBuilder();
        stringBuilder.append("Using first discovered WAN connection device: ");
        stringBuilder.append(device2);
        logger2.fine(stringBuilder.toString());
        Service findService = device2.findService(IP_SERVICE_TYPE);
        Service findService2 = device2.findService(PPP_SERVICE_TYPE);
        if (findService == null && findService2 == null) {
            Logger logger3 = log;
            StringBuilder stringBuilder2 = new StringBuilder();
            stringBuilder2.append("IGD doesn't support IP or PPP WAN connection service: ");
            stringBuilder2.append(device);
            logger3.fine(stringBuilder2.toString());
        }
        if (findService != null) {
            findService2 = findService;
        }
        return findService2;
    }

    protected void handleFailureMessage(String str) {
        log.warning(str);
    }
}
