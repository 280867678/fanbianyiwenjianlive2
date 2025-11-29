package org.fourthline.cling;

import java.io.PrintStream;
import org.fourthline.cling.model.message.header.STAllHeader;
import org.fourthline.cling.model.meta.LocalDevice;
import org.fourthline.cling.model.meta.RemoteDevice;
import org.fourthline.cling.registry.Registry;
import org.fourthline.cling.registry.RegistryListener;

public class Main {
    public static void main(String[] strArr) throws Exception {
        strArr = new RegistryListener() {
            public void remoteDeviceDiscoveryStarted(Registry registry, RemoteDevice remoteDevice) {
                registry = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Discovery started: ");
                stringBuilder.append(remoteDevice.getDisplayString());
                registry.println(stringBuilder.toString());
            }

            public void remoteDeviceDiscoveryFailed(Registry registry, RemoteDevice remoteDevice, Exception exception) {
                registry = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Discovery failed: ");
                stringBuilder.append(remoteDevice.getDisplayString());
                stringBuilder.append(" => ");
                stringBuilder.append(exception);
                registry.println(stringBuilder.toString());
            }

            public void remoteDeviceAdded(Registry registry, RemoteDevice remoteDevice) {
                registry = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Remote device available: ");
                stringBuilder.append(remoteDevice.getDisplayString());
                registry.println(stringBuilder.toString());
            }

            public void remoteDeviceUpdated(Registry registry, RemoteDevice remoteDevice) {
                registry = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Remote device updated: ");
                stringBuilder.append(remoteDevice.getDisplayString());
                registry.println(stringBuilder.toString());
            }

            public void remoteDeviceRemoved(Registry registry, RemoteDevice remoteDevice) {
                registry = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Remote device removed: ");
                stringBuilder.append(remoteDevice.getDisplayString());
                registry.println(stringBuilder.toString());
            }

            public void localDeviceAdded(Registry registry, LocalDevice localDevice) {
                registry = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Local device added: ");
                stringBuilder.append(localDevice.getDisplayString());
                registry.println(stringBuilder.toString());
            }

            public void localDeviceRemoved(Registry registry, LocalDevice localDevice) {
                registry = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Local device removed: ");
                stringBuilder.append(localDevice.getDisplayString());
                registry.println(stringBuilder.toString());
            }

            public void beforeShutdown(Registry registry) {
                PrintStream printStream = System.out;
                StringBuilder stringBuilder = new StringBuilder();
                stringBuilder.append("Before shutdown, the registry has devices: ");
                stringBuilder.append(registry.getDevices().size());
                printStream.println(stringBuilder.toString());
            }

            public void afterShutdown() {
                System.out.println("Shutdown of registry complete!");
            }
        };
        System.out.println("Starting Cling...");
        UpnpService upnpServiceImpl = new UpnpServiceImpl(new RegistryListener[]{strArr});
        System.out.println("Sending SEARCH message to all devices...");
        upnpServiceImpl.getControlPoint().search(new STAllHeader());
        System.out.println("Waiting 10 seconds before shutting down...");
        Thread.sleep(10000);
        System.out.println("Stopping Cling...");
        upnpServiceImpl.shutdown();
    }
}
