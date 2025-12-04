
public class Sms {

    Notify notify = new Notify();
// here we wrap the obj method in sending method and its okay to do that
// what is tight coupling ?
//  tight coupling is deppended on other class like here sms is depended on Notify 

    public void Sending(String send) {
        notify.Send(" Hello iam from sms" + send);
    }
}
