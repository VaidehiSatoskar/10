class Pattern{
        public static void main(String[] args){
                int R=4;
		int num=R;
                for(int i=1;i<=R;i++){
                        for(int j=i;j<=R;j++){
                                System.out.print(num+"  ");
                        }
			num--;
                        System.out.println();
                }
        }
}
