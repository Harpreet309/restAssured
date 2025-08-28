package All_requests;

import org.testng.Assert;

public class run_test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		String place_id = add_place_using_post_request.add_place_using_post();
		
		String updated_address = update_place_using_put.update_added_place(place_id);
		
		String Actual_address = get_place_details.get_details(place_id);
		
		Assert.assertEquals(Actual_address, updated_address);
		
	}

}
